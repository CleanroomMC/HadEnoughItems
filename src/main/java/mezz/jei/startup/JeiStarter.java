package mezz.jei.startup;

import com.google.common.base.Suppliers;
import mezz.jei.Internal;
import mezz.jei.Tags;
import mezz.jei.api.ICollapsibleGroupRegistry;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import mezz.jei.api.gui.IGhostIngredientHandler;
import mezz.jei.api.gui.IGlobalGuiHandler;
import mezz.jei.api.gui.IGuiScreenHandler;
import mezz.jei.api.gui.ISlotIngredientProvider;
import mezz.jei.api.search.ISearchIndexBuilder;
import mezz.jei.api.search.ISearchIndexBuilderFactory;
import mezz.jei.autocrafting.favorites.FavoriteRecipes;
import mezz.jei.bookmarks.BookmarkList;
import mezz.jei.config.Config;
import mezz.jei.gui.GuiEventHandler;
import mezz.jei.gui.GuiHelper;
import mezz.jei.gui.GuiScreenHelper;
import mezz.jei.gui.ghost.GhostIngredientDragManager;
import mezz.jei.gui.overlay.IngredientGridHistoryProvider;
import mezz.jei.gui.overlay.IngredientListOverlay;
import mezz.jei.gui.overlay.bookmarks.BookmarkOverlay;
import mezz.jei.gui.overlay.bookmarks.LeftAreaDispatcher;
import mezz.jei.gui.recipes.RecipesGui;
import mezz.jei.gui.textures.Textures;
import mezz.jei.ingredients.IngredientBlacklistInternal;
import mezz.jei.ingredients.group.CollapsibleGroupRegistry;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.ingredients.IngredientListElementFactory;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.input.InputHandler;
import mezz.jei.plugins.vanilla.VanillaPlugin;
import mezz.jei.recipes.RecipeRegistry;
import mezz.jei.runtime.JeiHelpers;
import mezz.jei.runtime.AdvancedSearchRegistry;
import mezz.jei.runtime.JeiRuntime;
import mezz.jei.search.BakedSubstringIndexBuilder;
import mezz.jei.runtime.SubtypeRegistry;
import mezz.jei.util.HEIThreadFactory;
import mezz.jei.util.ErrorUtil;
import mezz.jei.util.Log;
import mezz.jei.util.LoggedTimer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ProgressManager;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Supplier;

public class JeiStarter {
	private static final BlockingQueue<Runnable> CLIENT_STEPS = new LinkedBlockingQueue<>();
	@Nullable
	private static volatile Thread loader;
	@Nullable
	private static volatile CompletableFuture<Void> loading;
	/** client thread only */
	private static boolean stepping;

	private volatile boolean started;

	public void start(List<IModPlugin> plugins, Textures textures) {
		if (!Config.isStartInBackground()) {
			load(plugins, textures, false);
			return;
		}
		Log.get().info("Starting {} in the background", Tags.MOD_NAME);
		CompletableFuture<Void> future = new CompletableFuture<>();
		Thread thread = new Thread(() -> {
			try {
				load(plugins, textures, false);
				future.complete(null);
			} catch (Throwable t) {
				future.completeExceptionally(t);
			}
		}, Tags.MOD_NAME + " Start");
		thread.setDaemon(true);
		// Plugins
		thread.setContextClassLoader(Thread.currentThread().getContextClassLoader());
		loader = thread;
		loading = future;
		thread.start();
	}

	/**
	 * Whether HEI is still starting in the background. The client thread sees it end at the next tick's start.
	 */
	public static boolean isStarting() {
		return loading != null;
	}

	/**
	 * Whether the caller is the thread that starts HEI in the background.
	 */
	public static boolean onLoader() {
		return Thread.currentThread() == loader;
	}

	private static void onClient(Runnable step) {
		onClient(() -> {
			step.run();
			return null;
		});
	}

	/**
	 * Runs {@code step} on the client thread when the background start calls, else on the caller. Plugins run there,
	 * since they may touch GL or the client's state.
	 */
	private static <T> T onClient(Supplier<T> step) {
		if (!onLoader()) {
			return step.get();
		}
		FutureTask<T> task = new FutureTask<>(step::get);
		CLIENT_STEPS.add(task);
		try {
			return task.get();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new IllegalStateException("Interrupted while waiting for the client thread", e);
		} catch (ExecutionException e) {
			throw rethrow(e.getCause());
		}
	}

	/**
	 * Runs the steps the background start handed over, on the client thread, and rethrows its failure.
	 */
	public static void drain() {
		CompletableFuture<Void> future = loading;
		if (future == null || !Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
			return;
		}
		Runnable step;
		while ((step = CLIENT_STEPS.poll()) != null) {
			step(step);
		}
		if (future.isDone()) {
			finish(future);
		}
	}

	/**
	 * Waits on the client thread until the background start ends, running its steps meanwhile.
	 */
	public static void await() {
		CompletableFuture<Void> future = loading;
		if (future == null || stepping || !Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
			return;
		}
		long waiting = System.nanoTime();
		while (!future.isDone() || !CLIENT_STEPS.isEmpty()) {
			Runnable step;
			try {
				step = CLIENT_STEPS.poll(10, TimeUnit.MILLISECONDS);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new IllegalStateException("Interrupted while waiting for " + Tags.MOD_NAME + " to start", e);
			}
			if (step != null) {
				step(step);
			}
		}
		Log.get().info("Waited {} ms for {} to start", (System.nanoTime() - waiting) / 1_000_000, Tags.MOD_NAME);
		finish(future);
	}

	private static void step(Runnable step) {
		stepping = true;
		try {
			step.run();
		} finally {
			stepping = false;
		}
	}

	private static void finish(CompletableFuture<Void> future) {
		try {
			future.join();
		} catch (CompletionException e) {
			// Failed start stays, the next tick has to crash after logging scheduled task errors
			throw rethrow(e.getCause());
		}
		loading = null;
		loader = null;
	}

	private static RuntimeException rethrow(Throwable failure) {
		if (failure instanceof RuntimeException) {
			return (RuntimeException) failure;
		}
		if (failure instanceof Error) {
			throw (Error) failure;
		}
		return new IllegalStateException(failure);
	}

	public void load(List<IModPlugin> pluginList, Textures textures, boolean recipesOnly) {
		// A plugin that fails is dropped for this load only, the next reload tries it again
		List<IModPlugin> plugins = new ArrayList<>(pluginList);

		LoggedTimer totalTime = new LoggedTimer();
		totalTime.start("Starting " + Tags.MOD_NAME);

		if (started) {
			Log.get().warn("Reloading {}. Third-party plugins may leak memory when they are loaded again.", Tags.MOD_NAME);
			EntityPlayerSP player = Minecraft.getMinecraft().player;
			if (player != null) {
				player.sendMessage(new TextComponentTranslation("hei.chat.warning.reload"));
			}
		}

		IModIdHelper modIdHelper = ForgeModIdHelper.getInstance();
		ErrorUtil.setModIdHelper(modIdHelper);
		onClient(() -> registerModInfo(plugins, modIdHelper));

		SubtypeRegistry subtypeRegistry = new SubtypeRegistry();
		Internal.setSubtypeRegistry(subtypeRegistry);

		onClient(() -> registerItemSubtypes(plugins, subtypeRegistry));

		StackHelper stackHelper = new StackHelper(subtypeRegistry);
		stackHelper.enableUidCache();
		Internal.setStackHelper(stackHelper);

		IngredientBlacklistInternal blacklist = new IngredientBlacklistInternal();
		ModIngredientRegistration modIngredientRegistry = onClient(() -> registerIngredients(plugins));
		onClient(() -> registerIngredientAliases(plugins, modIngredientRegistry));
		IngredientRegistry ingredientRegistry = modIngredientRegistry.createIngredientRegistry(modIdHelper, blacklist);
		Internal.setIngredientRegistry(ingredientRegistry);

		GuiHelper guiHelper = new GuiHelper(ingredientRegistry, textures);
		JeiHelpers jeiHelpers = new JeiHelpers(guiHelper, ingredientRegistry, blacklist, stackHelper);
		Internal.setHelpers(jeiHelpers);

		ModRegistry modRegistry = new ModRegistry(jeiHelpers, ingredientRegistry);

		LoggedTimer timer = new LoggedTimer();
		timer.start("Registering recipe categories");
		onClient(() -> registerCategories(plugins, modRegistry));
		timer.stop();

		boolean reuseFilter = recipesOnly && Internal.hasIngredientFilter();
		ISearchIndexBuilderFactory newSearchIndexBuilderFactory = null;
		if (!reuseFilter) {
			timer.start("Registering advanced search");
			AdvancedSearchRegistry advancedSearchRegistry = new AdvancedSearchRegistry(createDefaultSearchIndexBuilderFactory());
			onClient(() -> registerAdvancedSearches(plugins, advancedSearchRegistry));
			newSearchIndexBuilderFactory = advancedSearchRegistry.getSearchIndexBuilderFactory();
			timer.stop();
		}
		ISearchIndexBuilderFactory filterSearchIndexBuilderFactory = newSearchIndexBuilderFactory;

		timer.start("Registering mod plugins");
		Supplier<IngredientFilter> filterBuilder = Suppliers.memoize(() -> {
			if (reuseFilter) {
				return null;
			}
			if (Internal.hasIngredientFilter()) {
				Internal.getIngredientFilter().cancelBuilds();
			}
			LoggedTimer filterTimer = new LoggedTimer();
			filterTimer.start("Building ingredient filter and search trees");
			IngredientFilter filter = new IngredientFilter(blacklist, IngredientListElementFactory.createBaseList(ingredientRegistry, modIdHelper),
					filterSearchIndexBuilderFactory);
			filterTimer.stop();
			return filter;
		});
		registerPlugins(plugins, modRegistry, filterBuilder);
		IngredientFilter newIngredientFilter = filterBuilder.get();
		timer.stop();

		timer.start("Building recipe registry");
		RecipeRegistry recipeRegistry = modRegistry.createRecipeRegistry(ingredientRegistry);
		timer.stop();

		IngredientFilter ingredientFilter;
		ISearchIndexBuilderFactory searchIndexBuilderFactory;
		if (newIngredientFilter == null) {
			ingredientFilter = Internal.getIngredientFilter();
			// The overlay built below registers itself again.
			ingredientFilter.clearListeners();
			ingredientFilter.rebindElements(ingredientRegistry);
			ingredientFilter.replaceBlacklist(blacklist);
			searchIndexBuilderFactory = ingredientFilter.getSearchIndexBuilderFactory();
		} else {
			ingredientFilter = newIngredientFilter;
			searchIndexBuilderFactory = filterSearchIndexBuilderFactory;
			onClient(() -> Internal.setIngredientFilter(ingredientFilter));
			if (started) {
				// No server join follows a reload, so the search service has to end on its own
				ingredientFilter.blockWhenBuilt();
			}
		}

		CollapsibleGroupRegistry collapsibleGroupRegistry = new CollapsibleGroupRegistry();
		Internal.setCollapsedGroupRegistry(collapsibleGroupRegistry);
		onClient(() -> registerCollapsibleGroups(plugins, collapsibleGroupRegistry));
		collapsibleGroupRegistry.loadCustomGroups();
		// A reused filter still caches the previous blacklist and groups.
		ingredientFilter.invalidateCache();

		BookmarkList bookmarkList = new BookmarkList(ingredientRegistry);
		Internal.setBookmarkList(bookmarkList);
		Internal.setIngredientHistory(new IngredientGridHistoryProvider(ingredientRegistry));

		timer.start("Building runtime");
		List<IAdvancedGuiHandler<?>> advancedGuiHandlers = modRegistry.getAdvancedGuiHandlers();
		List<IGlobalGuiHandler> globalGuiHandlers = modRegistry.getGlobalGuiHandlers();
		Map<Class, IGuiScreenHandler> guiScreenHandlers = modRegistry.getGuiScreenHandlers();
		Map<Class, IGhostIngredientHandler> ghostIngredientHandlers = modRegistry.getGhostIngredientHandlers();
		Map<Class, ISlotIngredientProvider> slotIngredientProviders = modRegistry.getSlotIngredientProviders();
		GuiScreenHelper guiScreenHelper = new GuiScreenHelper(ingredientRegistry, globalGuiHandlers, advancedGuiHandlers, ghostIngredientHandlers, slotIngredientProviders, guiScreenHandlers);
		GhostIngredientDragManager ghostIngredientDragManager = new GhostIngredientDragManager(guiScreenHelper, ingredientRegistry);
		IngredientListOverlay ingredientListOverlay = new IngredientListOverlay(ingredientFilter, ingredientRegistry, guiScreenHelper, ghostIngredientDragManager);

		BookmarkOverlay bookmarkOverlay = new BookmarkOverlay(bookmarkList, jeiHelpers.getGuiHelper(), guiScreenHelper);
		RecipesGui recipesGui = new RecipesGui(recipeRegistry, ingredientRegistry);
		JeiRuntime jeiRuntime = new JeiRuntime(recipeRegistry, ingredientListOverlay, bookmarkOverlay, recipesGui, ingredientFilter,
				searchIndexBuilderFactory);
		Internal.setRuntime(jeiRuntime);
		timer.stop();

		stackHelper.disableUidCache();

		onClient(() -> sendRuntime(plugins, jeiRuntime));

		LeftAreaDispatcher leftAreaDispatcher = new LeftAreaDispatcher(guiScreenHelper);
		leftAreaDispatcher.addContent(bookmarkOverlay);

		timer.start("Building favorites");
		FavoriteRecipes.load();
		timer.stop();

		timer.start("Building bookmarks");
		bookmarkList.loadBookmarks();
		timer.stop();

		GuiEventHandler guiEventHandler = new GuiEventHandler(guiScreenHelper, leftAreaDispatcher, ingredientListOverlay, recipeRegistry, ghostIngredientDragManager);
		onClient(() -> Internal.setGuiEventHandler(guiEventHandler));
		InputHandler inputHandler = new InputHandler(jeiRuntime, ingredientRegistry, ingredientListOverlay, guiScreenHelper, leftAreaDispatcher, bookmarkList, ghostIngredientDragManager);
		onClient(() -> Internal.setInputHandler(inputHandler));

		onClient(Config::checkForModNameFormatOverride);

		started = true;
		totalTime.stop();
	}

	public boolean hasStarted() {
		return started;
	}

	private static void registerModInfo(List<IModPlugin> plugins, IModIdHelper modIdHelper) {
		if (!(modIdHelper instanceof AbstractModIdHelper)) {
			return;
		}
		ModInfoRegistration registration = new ModInfoRegistration();
		ProgressManager.ProgressBar progressBar = Config.skipShowingProgressBar() ? null : ProgressManager.push("Registering mod info", plugins.size());
		for (IModPlugin plugin : plugins) {
			try {
				if (progressBar != null) {
					progressBar.step(plugin.getClass().getName());
				}
				plugin.registerModInfo(registration);
			} catch (RuntimeException | LinkageError e) {
				if (plugin instanceof VanillaPlugin) {
					throw e;
				}
				Log.get().error("Failed to register mod info for mod plugin: {}", plugin.getClass(), e);
			}
		}
		if (progressBar != null) {
			ProgressManager.pop(progressBar);
		}
		((AbstractModIdHelper) modIdHelper).setModAliases(registration.getModAliases());
	}

	private static void registerIngredientAliases(List<IModPlugin> plugins, ModIngredientRegistration registration) {
		ProgressManager.ProgressBar progressBar = Config.skipShowingProgressBar() ? null : ProgressManager.push("Registering ingredient aliases", plugins.size());
		for (IModPlugin plugin : plugins) {
			try {
				if (progressBar != null) {
					progressBar.step(plugin.getClass().getName());
				}
				plugin.registerIngredientAliases(registration);
			} catch (RuntimeException | LinkageError e) {
				if (plugin instanceof VanillaPlugin) {
					throw e;
				}
				Log.get().error("Failed to register ingredient aliases for mod plugin: {}", plugin.getClass(), e);
			}
		}
		if (progressBar != null) {
			ProgressManager.pop(progressBar);
		}
	}

	private static void registerItemSubtypes(List<IModPlugin> plugins, SubtypeRegistry subtypeRegistry) {
		if (Config.skipShowingProgressBar()) {
			Iterator<IModPlugin> iterator = plugins.iterator();
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				try {
					plugin.registerSubtypes(subtypeRegistry);
				} catch (RuntimeException | LinkageError e) {
					Log.get().error("Failed to register item subtypes for mod plugin: {}", plugin.getClass(), e);
					iterator.remove();
				}
			}
		} else {
			ProgressManager.ProgressBar progressBar = ProgressManager.push("Registering item subtypes", plugins.size());
			Iterator<IModPlugin> iterator = plugins.iterator();
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				try {
					progressBar.step(plugin.getClass().getName());
					plugin.registerSubtypes(subtypeRegistry);
				} catch (RuntimeException | LinkageError e) {
					Log.get().error("Failed to register item subtypes for mod plugin: {}", plugin.getClass(), e);
					iterator.remove();
				}
			}
			ProgressManager.pop(progressBar);
		}
	}

	private static ModIngredientRegistration registerIngredients(List<IModPlugin> plugins) {
		ModIngredientRegistration modIngredientRegistry;
		if (Config.skipShowingProgressBar()) {
			modIngredientRegistry = new ModIngredientRegistration();

			Iterator<IModPlugin> iterator = plugins.iterator();
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				try {
					plugin.registerIngredients(modIngredientRegistry);
				} catch (RuntimeException | LinkageError e) {
					if (plugin instanceof VanillaPlugin) {
						throw e;
					} else {
						Log.get().error("Failed to register Ingredients for mod plugin: {}", plugin.getClass(), e);
						iterator.remove();
					}
				}
			}
		} else {
			ProgressManager.ProgressBar progressBar = ProgressManager.push("Registering ingredients", plugins.size());
			modIngredientRegistry = new ModIngredientRegistration();

			Iterator<IModPlugin> iterator = plugins.iterator();
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				try {
					progressBar.step(plugin.getClass().getName());
					plugin.registerIngredients(modIngredientRegistry);
				} catch (RuntimeException | LinkageError e) {
					if (plugin instanceof VanillaPlugin) {
						throw e;
					} else {
						Log.get().error("Failed to register Ingredients for mod plugin: {}", plugin.getClass(), e);
						iterator.remove();
					}
				}
			}
			ProgressManager.pop(progressBar);
		}
		return modIngredientRegistry;
	}

	private static void registerCategories(List<IModPlugin> plugins, ModRegistry modRegistry) {
		if (Config.skipShowingProgressBar()) {
			Iterator<IModPlugin> iterator = plugins.iterator();
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				try {
					long start_time = System.currentTimeMillis();
					Log.get().debug("Registering categories: {} ...", plugin.getClass().getName());
					plugin.registerCategories(modRegistry);
					long timeElapsedMs = System.currentTimeMillis() - start_time;
					Log.get().debug("Registered  categories: {} in {} ms", plugin.getClass().getName(), timeElapsedMs);
				} catch (AbstractMethodError ignored) {
					// legacy plugins do not implement registerCategories
				} catch (RuntimeException | LinkageError e) {
					Log.get().error("Failed to register mod categories: {}", plugin.getClass(), e);
					iterator.remove();
				}
			}
		} else {
			ProgressManager.ProgressBar progressBar = ProgressManager.push("Registering categories", plugins.size());
			Iterator<IModPlugin> iterator = plugins.iterator();
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				try {
					progressBar.step(plugin.getClass().getName());
					long start_time = System.currentTimeMillis();
					Log.get().debug("Registering categories: {} ...", plugin.getClass().getName());
					plugin.registerCategories(modRegistry);
					long timeElapsedMs = System.currentTimeMillis() - start_time;
					Log.get().debug("Registered  categories: {} in {} ms", plugin.getClass().getName(), timeElapsedMs);
				} catch (AbstractMethodError ignored) {
					// legacy plugins do not implement registerCategories
				} catch (RuntimeException | LinkageError e) {
					Log.get().error("Failed to register mod categories: {}", plugin.getClass(), e);
					iterator.remove();
				}
			}
			ProgressManager.pop(progressBar);
		}
	}

	/**
	 * Runs {@code alongside} on the calling thread while the plugins register on worker threads, or after them when serial.
	 */
	private static void registerPlugins(List<IModPlugin> plugins, ModRegistry modRegistry, Supplier<?> alongside) {
		int workers = Math.min(plugins.size(), Runtime.getRuntime().availableProcessors() - 2);
		boolean parallel = workers > 1 && Config.isPluginRegistrationParallel();
		ExecutorService executor = parallel ? Executors.newFixedThreadPool(workers, new HEIThreadFactory("HEI Plugin Registration")) : null;
		List<ModRegistry> registrations = new ArrayList<>(plugins.size());
		List<CompletableFuture<Boolean>> results = new ArrayList<>(plugins.size());
		ProgressManager.ProgressBar progressBar = Config.skipShowingProgressBar() ? null : ProgressManager.push("Registering plugins", plugins.size());
		try {
			// Specific compatibility zzz
			if (parallel) {
				boolean evilCraftLoaded = Loader.isModLoaded("evilcraft");
				CompletableFuture<Boolean> ready = CompletableFuture.completedFuture(true);
				CompletableFuture<Boolean> sharedTankRegistration = ready;
				for (IModPlugin plugin : plugins) {
					String pluginClass = plugin.getClass().getName();
					// GroovyScript keeps its registry to edit plugins' catalysts, register it on the shared one below
					if (pluginClass.equals("com.cleanroommc.groovyscript.compat.mods.jei.JeiPlugin")) {
						registrations.add(modRegistry);
						results.add(null);
						continue;
					}
					ModRegistry registration = modRegistry.createPluginRegistry();
					registrations.add(registration);
					// Both plugins fill and drain EvilCraft chalices that share a tank even after copying the stack
					boolean scansSharedTanks = evilCraftLoaded
							&& (pluginClass.equals("crazypants.enderio.machines.integration.jei.MachinesPlugin")
							|| pluginClass.equals("cofh.thermalexpansion.plugins.jei.JEIPluginTE"));
					CompletableFuture<Boolean> previous = scansSharedTanks ? sharedTankRegistration : ready;
					CompletableFuture<Boolean> result = previous.thenApplyAsync(ignored -> registerPlugin(plugin, registration), executor);
					results.add(result);
					if (scansSharedTanks) {
						sharedTankRegistration = result;
					}
				}
			}
			if (parallel) {
				alongside.get();
			}
			Iterator<IModPlugin> iterator = plugins.iterator();
			int index = 0;
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				if (progressBar != null) {
					progressBar.step(plugin.getClass().getName());
				}
				boolean registered;
				CompletableFuture<Boolean> result = parallel ? results.get(index) : null;
				if (result != null) {
					registered = result.join();
					try {
						modRegistry.mergePluginRegistry(registrations.get(index));
					} catch (RuntimeException | LinkageError e) {
						Log.get().error("Failed to merge registrations for mod plugin: {}", plugin.getClass(), e);
						registered = false;
					}
				} else {
					registered = registerPlugin(plugin, modRegistry);
				}
				if (!registered) {
					iterator.remove();
				}
				index++;
			}
			if (!parallel) {
				alongside.get();
			}
		} catch (CompletionException e) {
			if (e.getCause() instanceof Error) {
				throw (Error) e.getCause();
			}
			throw e;
		} finally {
			if (executor != null) {
				executor.shutdownNow();
			}
			if (progressBar != null && progressBar.getStep() == progressBar.getSteps()) {
				ProgressManager.pop(progressBar);
			}
		}
	}

	private static boolean registerPlugin(IModPlugin plugin, ModRegistry modRegistry) {
		try {
			long start = System.currentTimeMillis();
			Log.get().debug("Registering plugin: {} ...", plugin.getClass().getName());
			onClient(() -> plugin.register(modRegistry));
			Log.get().debug("Registered  plugin: {} in {} ms", plugin.getClass().getName(), System.currentTimeMillis() - start);
			return true;
		} catch (RuntimeException | LinkageError e) {
			Log.get().error("Failed to register mod plugin: {}", plugin.getClass(), e);
			return false;
		}
	}

	private static void registerCollapsibleGroups(List<IModPlugin> plugins, ICollapsibleGroupRegistry registry) {
		if (Config.skipShowingProgressBar()) {
			Iterator<IModPlugin> iterator = plugins.iterator();
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				try {
					long start_time = System.currentTimeMillis();
					Log.get().debug("Registering collapsible groups: {} ...", plugin.getClass().getName());
					plugin.registerCollapsibleGroups(registry);
					long timeElapsedMs = System.currentTimeMillis() - start_time;
					Log.get().debug("Registered  collapsible groups: {} in {} ms", plugin.getClass().getName(), timeElapsedMs);
				} catch (RuntimeException | LinkageError e) {
					Log.get().error("Failed to register mod collapsible groups: {}", plugin.getClass(), e);
					iterator.remove();
				}
			}
		} else {
			ProgressManager.ProgressBar progressBar = ProgressManager.push("Registering collapsible groups", plugins.size());
			Iterator<IModPlugin> iterator = plugins.iterator();
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				try {
					progressBar.step(plugin.getClass().getName());
					long start_time = System.currentTimeMillis();
					Log.get().debug("Registering collapsible groups: {} ...", plugin.getClass().getName());
					plugin.registerCollapsibleGroups(registry);
					long timeElapsedMs = System.currentTimeMillis() - start_time;
					Log.get().debug("Registered  collapsible groups: {} in {} ms", plugin.getClass().getName(), timeElapsedMs);
				} catch (RuntimeException | LinkageError e) {
					Log.get().error("Failed to register mod collapsible groups: {}", plugin.getClass(), e);
					iterator.remove();
				}
			}
			ProgressManager.pop(progressBar);
		}
	}

	private static ISearchIndexBuilderFactory createDefaultSearchIndexBuilderFactory() {
		return new ISearchIndexBuilderFactory() {
			@Override
			public <T> ISearchIndexBuilder<T> create() {
				return new BakedSubstringIndexBuilder<>();
			}
		};
	}

	private static void registerAdvancedSearches(List<IModPlugin> plugins, AdvancedSearchRegistry registry) {
		Iterator<IModPlugin> iterator = plugins.iterator();
		while (iterator.hasNext()) {
			IModPlugin plugin = iterator.next();
			try {
				plugin.registerAdvancedSearch(registry);
			} catch (RuntimeException | LinkageError e) {
				Log.get().error("Failed to register advanced search for mod plugin: {}", plugin.getClass(), e);
				iterator.remove();
			}
		}
	}

	private static void sendRuntime(List<IModPlugin> plugins, IJeiRuntime jeiRuntime) {
		if (Config.skipShowingProgressBar()) {
			Iterator<IModPlugin> iterator = plugins.iterator();
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				try {
					long start_time = System.currentTimeMillis();
					Log.get().debug("Sending runtime to plugin: {} ...", plugin.getClass().getName());
					plugin.onRuntimeAvailable(jeiRuntime);
					long timeElapsedMs = System.currentTimeMillis() - start_time;
					if (timeElapsedMs > 100) {
						Log.get().warn("Sending runtime to plugin: {} took {} ms", plugin.getClass().getName(), timeElapsedMs);
					}
				} catch (RuntimeException | LinkageError e) {
					Log.get().error("Sending runtime to plugin failed: {}", plugin.getClass(), e);
					iterator.remove();
				}
			}
		} else {
			ProgressManager.ProgressBar progressBar = ProgressManager.push("Sending Runtime", plugins.size());
			Iterator<IModPlugin> iterator = plugins.iterator();
			while (iterator.hasNext()) {
				IModPlugin plugin = iterator.next();
				try {
					progressBar.step(plugin.getClass().getName());
					long start_time = System.currentTimeMillis();
					Log.get().debug("Sending runtime to plugin: {} ...", plugin.getClass().getName());
					plugin.onRuntimeAvailable(jeiRuntime);
					long timeElapsedMs = System.currentTimeMillis() - start_time;
					if (timeElapsedMs > 100) {
						Log.get().warn("Sending runtime to plugin: {} took {} ms", plugin.getClass().getName(), timeElapsedMs);
					}
				} catch (RuntimeException | LinkageError e) {
					Log.get().error("Sending runtime to plugin failed: {}", plugin.getClass(), e);
					iterator.remove();
				}
			}
			ProgressManager.pop(progressBar);
		}
	}

}
