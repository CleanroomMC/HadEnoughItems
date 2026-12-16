package mezz.jei.recipes;

import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.*;
import mezz.jei.Internal;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.gui.IRecipeLayoutDrawable;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.*;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.collect.ListMultiMap;
import mezz.jei.collect.SetMultiMap;
import mezz.jei.collect.Table;
import mezz.jei.config.Config;
import mezz.jei.config.Constants;
import mezz.jei.gui.Focus;
import mezz.jei.gui.recipes.RecipeClickableArea;
import mezz.jei.gui.recipes.RecipeLayout;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.ingredients.Ingredients;
import mezz.jei.plugins.vanilla.furnace.SmeltingRecipe;
import mezz.jei.plugins.vanilla.ingredients.item.ItemStackHelper;
import mezz.jei.util.HEIThreadFactory;
import mezz.jei.util.ErrorUtil;
import mezz.jei.util.Log;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.ProgressManager;

import javax.annotation.Nullable;
import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

public class RecipeRegistry implements IRecipeRegistry {
	private static final int RECIPE_BATCH_SIZE = 512;

	private final Object2LongMap<IRecipeWrapper> recipeIds;
	private final IngredientRegistry ingredientRegistry;
	@Deprecated
	private final ImmutableList<IRecipeHandler> unsortedRecipeHandlers;
	private final ImmutableMultimap<String, IRecipeHandler> recipeHandlers;
	private final ImmutableList<IRecipeCategory> recipeCategories;
	private final Set<String> hiddenRecipeCategoryUids = new ObjectOpenHashSet<>();
	private final List<IRecipeCategory> recipeCategoriesVisibleCache = new ArrayList<>();
	private final ImmutableTable<Class, String, IRecipeTransferHandler> recipeTransferHandlers;
	private final ImmutableMultimap<Class<? extends GuiContainer>, RecipeClickableArea> recipeClickableAreasMap;
	private final ImmutableListMultimap<IRecipeCategory, Object> recipeCatalysts;
	private final ImmutableMap<String, IRecipeCategory> recipeCategoriesMap;
	private final RecipeCategoryComparator recipeCategoryComparator;
	private final Table<String, Object, IRecipeWrapper> wrapperMaps = new Table<>(new Object2ObjectOpenHashMap<>(), Reference2ObjectOpenHashMap::new); // used when removing recipes
	private final Map<IRecipeCategory, Long2ObjectMap<IRecipeWrapper>> recipeWrappersByCategory = new Object2ObjectOpenHashMap<>();
	private final ListMultiMap<IRecipeCategory, IRecipeWrapper> recipeWrappersForCategories = new ListMultiMap<>();
	private final RecipeMap recipeInputMap;
	private final RecipeMap recipeOutputMap;
	private final List<RecipeRegistryPluginSafeWrapper> plugins = new ArrayList<>();
	private final SetMultiMap<String, IRecipeWrapper> hiddenRecipes = new SetMultiMap<>(ReferenceOpenHashSet::new); // recipe category uid key

	public RecipeRegistry(
			List<IRecipeCategory> recipeCategories,
			List<IRecipeHandler> unsortedRecipeHandlers,
			ListMultiMap<String, IRecipeHandler> recipeHandlers,
			ImmutableTable<Class, String, IRecipeTransferHandler> recipeTransferHandlers,
			List<Object> unsortedRecipes,
			ListMultiMap<String, Object> recipes,
			ListMultiMap<Class<? extends GuiContainer>, RecipeClickableArea> recipeClickableAreasMap,
			ListMultiMap<String, Object> recipeCatalysts,
			IngredientRegistry ingredientRegistry,
			List<IRecipeRegistryPlugin> plugins
	) {
		this.ingredientRegistry = ingredientRegistry;
		this.recipeTransferHandlers = recipeTransferHandlers;
		this.recipeHandlers = recipeHandlers.toImmutable();
		this.unsortedRecipeHandlers = buildRecipeHandlersList(unsortedRecipeHandlers);
		this.recipeClickableAreasMap = recipeClickableAreasMap.toImmutable();

		this.recipeCategories = ImmutableList.copyOf(recipeCategories);
		this.recipeCategoryComparator = new RecipeCategoryComparator(recipeCategories);
		this.recipeCategoriesMap = buildRecipeCategoriesMap(recipeCategories);
		this.recipeInputMap = new RecipeMap(recipeCategoryComparator, ingredientRegistry);
		this.recipeOutputMap = new RecipeMap(recipeCategoryComparator, ingredientRegistry);

		int recipeCount = recipes.getTotalSize() + unsortedRecipes.size();
		this.recipeIds = new Object2LongOpenHashMap<>(recipeCount);
		ItemStackHelper itemStackHelper = null;
		if (ingredientRegistry.getRegisteredIngredientTypes().contains(VanillaTypes.ITEM)) {
			IIngredientHelper<ItemStack> itemHelper = ingredientRegistry.getIngredientHelper(VanillaTypes.ITEM);
			if (itemHelper instanceof ItemStackHelper) {
				itemStackHelper = (ItemStackHelper) itemHelper;
				itemStackHelper.reserveRecipeCache(recipeCount);
			}
		}
		try {
			addRecipes(unsortedRecipes, recipes, recipeCount);
		} finally {
			if (itemStackHelper != null) {
				itemStackHelper.releaseRecipeHashCache();
			}
		}

		ImmutableListMultimap.Builder<IRecipeCategory, Object> recipeCatalystsBuilder = ImmutableListMultimap.builder();
		ImmutableMultimap.Builder<String, String> categoriesForRecipeCatalystKeysBuilder = ImmutableMultimap.builder();

		for (Map.Entry<String, List<Object>> recipeCatalystEntry : recipeCatalysts.entrySet()) {
			String recipeCategoryUid = recipeCatalystEntry.getKey();
			IRecipeCategory recipeCategory = recipeCategoriesMap.get(recipeCategoryUid);
			if (recipeCategory != null) {
				Collection<Object> catalystIngredients = recipeCatalystEntry.getValue();
				recipeCatalystsBuilder.putAll(recipeCategory, catalystIngredients);
				for (Object catalystIngredient : catalystIngredients) {
					IIngredientType ingredientType = ingredientRegistry.getIngredientType(catalystIngredient);
					@SuppressWarnings("unchecked")
					IIngredientHelper ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
					//noinspection unchecked
					recipeInputMap.addRecipeCategory(recipeCategory, catalystIngredient, ingredientHelper);
					String catalystIngredientKey = getUniqueId(catalystIngredient);
					categoriesForRecipeCatalystKeysBuilder.put(catalystIngredientKey, recipeCategoryUid);
				}
			}
		}

		this.recipeCatalysts = recipeCatalystsBuilder.build();
		ImmutableMultimap<String, String> categoriesForRecipeCatalystKeys = categoriesForRecipeCatalystKeysBuilder.build();

		IRecipeRegistryPlugin internalRecipeRegistryPlugin = new InternalRecipeRegistryPlugin(this, categoriesForRecipeCatalystKeys, ingredientRegistry, recipeCategoriesMap, recipeInputMap, recipeOutputMap, recipeWrappersForCategories);
		this.plugins.add(new RecipeRegistryPluginSafeWrapper(internalRecipeRegistryPlugin));
		for (IRecipeRegistryPlugin plugin : plugins) {
			this.plugins.add(new RecipeRegistryPluginSafeWrapper(plugin));
		}
	}

	@SuppressWarnings("unchecked")
	private long calculateId(IRecipeCategory<?> category, Ingredients ingredients) {
		long hash = 0;
		for (IIngredientType<?> type : Internal.getIngredientRegistry().getCraftableIngredientTypes()) {
			for (List<?> slot : ingredients.getInputs(type)) {
				for (Object ingredient : slot) {
					if (ingredient != null) {
						hash = (long) this.ingredientRegistry.getIngredientHelper(ingredient).getHash(ingredient) + hash * 31;
					}
				}
			}
		}
		for (IIngredientType<?> type : Internal.getIngredientRegistry().getCraftableIngredientTypes()) {
			for (List<?> slot : ingredients.getOutputs(type)) {
				for (Object ingredient : slot) {
					if (ingredient != null) {
						hash = (long) this.ingredientRegistry.getIngredientHelper(ingredient).getHash(ingredient) + hash * 31;
					}
				}
			}
		}
		hash = category.getUid().hashCode() + hash * 31;
		return hash;
	}

	private <T> String getUniqueId(T ingredient) {
		IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredient);
		return ingredientHelper.getUniqueId(ingredient);
	}

	private static ImmutableMap<String, IRecipeCategory> buildRecipeCategoriesMap(List<IRecipeCategory> recipeCategories) {
		ImmutableMap.Builder<String, IRecipeCategory> mapBuilder = ImmutableMap.builder();
		for (IRecipeCategory recipeCategory : recipeCategories) {
			mapBuilder.put(recipeCategory.getUid(), recipeCategory);
		}
		return mapBuilder.build();
	}

	private static ImmutableList<IRecipeHandler> buildRecipeHandlersList(List<IRecipeHandler> recipeHandlers) {
		ImmutableList.Builder<IRecipeHandler> listBuilder = ImmutableList.builder();
		Set<Class> recipeHandlerClasses = new HashSet<>();
		for (IRecipeHandler recipeHandler : recipeHandlers) {
			if (recipeHandler == null) {
				continue;
			}

			Class recipeClass = recipeHandler.getRecipeClass();
			if (recipeHandlerClasses.contains(recipeClass)) {
				Log.get().error("A Recipe Handler has already been registered for this recipe class: {}", recipeClass.getName());
				continue;
			}

			recipeHandlerClasses.add(recipeClass);
			listBuilder.add(recipeHandler);
		}
		return listBuilder.build();
	}

	private void addRecipes(List<Object> unsortedRecipes, ListMultiMap<String, Object> recipes, int recipeCount) {
		List<Object> allRecipes = new ArrayList<>(recipeCount);
		List<String> recipeCategoryUids = new ArrayList<>(recipeCount);
		for (Map.Entry<String, List<Object>> entry : recipes.entrySet()) {
			String recipeCategoryUid = entry.getKey();
			IRecipeCategory category = recipeCategoriesMap.get(recipeCategoryUid);
			if (category != null && entry.getValue().size() > 16 && !Config.isRecipeCategoryDisabled(recipeCategoryUid)) {
				recipeWrappersByCategory.computeIfAbsent(category, ignored -> new Long2ObjectOpenHashMap<>(entry.getValue().size()));
			}
			for (Object recipe : entry.getValue()) {
				allRecipes.add(recipe);
				recipeCategoryUids.add(recipeCategoryUid);
			}
		}
		for (Object recipe : unsortedRecipes) {
			allRecipes.add(recipe);
			recipeCategoryUids.add(null);
		}

		ProgressManager.ProgressBar progressBar = Config.skipShowingProgressBar() ? null : ProgressManager.push("Loading recipes", recipeCount);
		int workers = Math.min(Runtime.getRuntime().availableProcessors(), recipeCount / RECIPE_BATCH_SIZE);
		ExecutorService executor = workers > 1 && Config.isRecipeLoadingParallel() ?
			Executors.newFixedThreadPool(workers, new HEIThreadFactory("HEI Recipe Loader")) : null;
		try {
			if (executor == null) {
				for (int i = 0; i < recipeCount; i++) {
					if (progressBar != null) {
						progressBar.step("");
					}
					Object recipe = allRecipes.get(i);
					addRecipe(recipe, recipe.getClass(), recipeCategoryUids.get(i));
				}
				return;
			}
			List<Future<PreparedRecipe[]>> batches = new ArrayList<>(recipeCount / RECIPE_BATCH_SIZE + 1);
			for (int start = 0; start < recipeCount; start += RECIPE_BATCH_SIZE) {
				int from = start;
				int to = Math.min(start + RECIPE_BATCH_SIZE, recipeCount);
				batches.add(executor.submit(() -> {
					PreparedRecipe[] prepared = new PreparedRecipe[to - from];
					for (int i = from; i < to; i++) {
						prepared[i - from] = prepareRecipe(allRecipes.get(i), recipeCategoryUids.get(i));
					}
					return prepared;
				}));
			}
			int index = 0;
			for (int b = 0; b < batches.size(); b++) {
				PreparedRecipe[] batch = batches.get(b).get();
				batches.set(b, null);
				for (PreparedRecipe prepared : batch) {
					if (progressBar != null) {
						progressBar.step("");
					}
					if (prepared != null) {
						addPreparedRecipe(prepared);
					} else {
						Object recipe = allRecipes.get(index);
						addRecipe(recipe, recipe.getClass(), recipeCategoryUids.get(index));
					}
					index++;
				}
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new RuntimeException(e);
		} catch (ExecutionException e) {
			throw new RuntimeException(e.getCause());
		} finally {
			if (executor != null) {
				executor.shutdownNow();
			}
			if (progressBar != null) {
				ProgressManager.pop(progressBar);
			}
		}
	}

	/**
	 * Runs the plugin code for a recipe and resolves its ingredient ids without touching the registry's maps.
	 *
	 * @return null when the recipe is skipped, invalid or fails, so the loading thread adds it the normal way and logs why
	 */
	@Nullable
	private PreparedRecipe prepareRecipe(Object recipe, @Nullable String recipeCategoryUid) {
		try {
			Class<?> recipeClass = recipe.getClass();
			if (recipeCategoryUid == null) {
				IRecipeHandler<Object> recipeHandler = getRecipeHandler(recipeClass, null);
				if (recipeHandler == null) {
					return null;
				}
				recipeCategoryUid = recipeHandler.getRecipeCategoryUid(recipe);
			}
			IRecipeCategory recipeCategory = recipeCategoriesMap.get(recipeCategoryUid);
			if (recipeCategory == null || Config.isRecipeCategoryDisabled(recipeCategoryUid)) {
				return null;
			}
			IRecipeHandler<Object> recipeHandler = getRecipeHandler(recipeClass, recipeCategoryUid);
			IRecipeWrapper recipeWrapper;
			if (recipeHandler != null) {
				if (!recipeHandler.isRecipeValid(recipe)) {
					return null;
				}
				recipeWrapper = recipeHandler.getRecipeWrapper(recipe);
			} else if (recipe instanceof IRecipeWrapper) {
				recipeWrapper = (IRecipeWrapper) recipe;
			} else {
				return null;
			}
			Ingredients ingredients = getIngredients(recipeWrapper);
			List<String> inputKeys = new ArrayList<>();
			List<String> outputKeys = new ArrayList<>();
			//noinspection unchecked
			ingredients.forEachInputIngredient((type, inputs) -> recipeInputMap.collectKeys(type, inputs, inputKeys));
			//noinspection unchecked
			ingredients.forEachOutputIngredient((type, outputs) -> recipeOutputMap.collectKeys(type, outputs, outputKeys));
			return new PreparedRecipe(recipe, recipeCategory, recipeWrapper, inputKeys, outputKeys, calculateId(recipeCategory, ingredients));
		} catch (RuntimeException | LinkageError e) {
			return null;
		}
	}

	private void addPreparedRecipe(PreparedRecipe prepared) {
		IRecipeCategory recipeCategory = prepared.recipeCategory;
		String recipeCategoryUid = recipeCategory.getUid();
		// A recipe registered twice keeps its first wrapper
		IRecipeWrapper recipeWrapper = wrapperMaps.get(recipeCategoryUid, prepared.recipe);
		if (recipeWrapper == null) {
			recipeWrapper = prepared.recipeWrapper;
			wrapperMaps.put(recipeCategoryUid, prepared.recipe, recipeWrapper);
		}
		recipeInputMap.addRecipe(recipeWrapper, recipeCategory, prepared.inputKeys);
		recipeOutputMap.addRecipe(recipeWrapper, recipeCategory, prepared.outputKeys);
		addRecipeToCategory(recipeWrapper, recipeCategory, prepared.recipeId);
	}

	private static final class PreparedRecipe {
		private final Object recipe;
		private final IRecipeCategory recipeCategory;
		private final IRecipeWrapper recipeWrapper;
		private final List<String> inputKeys;
		private final List<String> outputKeys;
		private final long recipeId;

		private PreparedRecipe(Object recipe, IRecipeCategory recipeCategory, IRecipeWrapper recipeWrapper, List<String> inputKeys, List<String> outputKeys, long recipeId) {
			this.recipe = recipe;
			this.recipeCategory = recipeCategory;
			this.recipeWrapper = recipeWrapper;
			this.inputKeys = inputKeys;
			this.outputKeys = outputKeys;
			this.recipeId = recipeId;
		}
	}

	@Override
	public <V> IFocus<V> createFocus(IFocus.Mode mode, V ingredient) {
		return new Focus<>(mode, ingredient);
	}

	@Override
	@Deprecated
	public void addRecipe(Object recipe) {
		ErrorUtil.checkNotNull(recipe, "recipe");
		ErrorUtil.assertMainThread();

		addRecipe(recipe, recipe.getClass(), null);
	}

	@Override
	@Deprecated
	public void addRecipe(IRecipeWrapper recipe, String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipe, "recipe");
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		ErrorUtil.assertMainThread();
		if (Config.isRecipeCategoryDisabled(recipeCategoryUid)) {
			return;
		}

		IRecipeCategory recipeCategory = getRecipeCategory(recipeCategoryUid);
		if (recipeCategory == null) {
			Log.get().error("No recipe category registered for recipeCategoryUid: {}", recipeCategoryUid);
			return;
		}

		if (hiddenRecipes.contains(recipeCategoryUid, recipe)) {
			unhideRecipe(recipe, recipeCategoryUid);
		} else {
			addRecipe(recipe, recipe, recipeCategory);
		}
	}

	private <T> void addRecipe(T recipe, Class<? extends T> recipeClass, @Nullable String recipeCategoryUid) {
		if (recipeCategoryUid == null) {
			IRecipeHandler<T> recipeHandler = getRecipeHandler(recipeClass, null);
			if (recipeHandler != null) {
				recipeCategoryUid = recipeHandler.getRecipeCategoryUid(recipe);
			} else {
				Log.get().error("Could not determine recipe category for recipe: {}", recipeClass);
				return;
			}
		}
		if (Config.isRecipeCategoryDisabled(recipeCategoryUid)) {
			return;
		}

		IRecipeCategory recipeCategory = getRecipeCategory(recipeCategoryUid);
		if (recipeCategory == null) {
			Log.get().error("No recipe category registered for recipeCategoryUid: {}", recipeCategoryUid);
			return;
		}

		IRecipeWrapper recipeWrapper = getRecipeWrapper(recipe, recipeClass, recipeCategoryUid);
		if (recipeWrapper != null) {
			addRecipe(recipe, recipeWrapper, recipeCategory);
		} else {
			Log.get().debug("No recipe wrapper for recipe: {}", ErrorUtil.getNameForRecipe(recipe));
		}
	}

	@Override
	@Nullable
	public IRecipeCategory getRecipeCategory(String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		return recipeCategoriesMap.get(recipeCategoryUid);
	}

	private static <T> void logBrokenRecipeHandler(T recipe, IRecipeHandler<T> recipeHandler, Throwable e) {
		StringBuilder recipeInfoBuilder = new StringBuilder();
		try {
			recipeInfoBuilder.append(recipe);
		} catch (RuntimeException e2) {
			Log.get().error("Failed recipe.toString", e2);
			recipeInfoBuilder.append(recipe.getClass());
		}
		recipeInfoBuilder.append("\nRecipe Handler failed to create recipe wrapper\n");
		recipeInfoBuilder.append(recipeHandler.getClass());
		Log.get().error("{}", recipeInfoBuilder.toString(), e);
	}

	private <T> void addRecipe(T recipe, IRecipeWrapper recipeWrapper, IRecipeCategory recipeCategory) {
		try {
			addRecipeUnchecked(recipe, recipeWrapper, recipeCategory);
		} catch (BrokenCraftingRecipeException e) {
			Log.get().error("Found a broken crafting recipe.", e);
		} catch (RuntimeException | LinkageError e) {
			String recipeInfo = ErrorUtil.getInfoFromRecipe(recipe, recipeWrapper);
			Log.get().error("Found a broken recipe: {}\n", recipeInfo, e);
		}
	}

	private <T> void addRecipeUnchecked(T recipe, IRecipeWrapper recipeWrapper, IRecipeCategory recipeCategory) {
		wrapperMaps.put(recipeCategory.getUid(), recipe, recipeWrapper);

		Ingredients ingredients = getIngredients(recipeWrapper);

		//noinspection unchecked
		ingredients.forEachInputIngredient((type, inputs) -> recipeInputMap.addRecipe(recipeWrapper, recipeCategory, type, inputs));
		//noinspection unchecked
		ingredients.forEachOutputIngredient((type, outputs) -> recipeOutputMap.addRecipe(recipeWrapper, recipeCategory, type, outputs));

		addRecipeToCategory(recipeWrapper, recipeCategory, calculateId(recipeCategory, ingredients));
	}

	private void addRecipeToCategory(IRecipeWrapper recipeWrapper, IRecipeCategory recipeCategory, long recipeId) {
		recipeWrappersForCategories.put(recipeCategory, recipeWrapper);
		recipeIds.put(recipeWrapper, recipeId);
		recipeWrappersByCategory.computeIfAbsent(recipeCategory, category -> new Long2ObjectOpenHashMap<>()).put(recipeId, recipeWrapper);
		unhideRecipe(recipeWrapper, recipeCategory.getUid());
	}

	public Ingredients getIngredients(IRecipeWrapper recipeWrapper) {
		Ingredients ingredients = new Ingredients();
		recipeWrapper.getIngredients(ingredients);
		return ingredients;
	}

	@Deprecated
	@Override
	public void removeRecipe(Object recipe) {
		ErrorUtil.checkNotNull(recipe, "recipe");
		ErrorUtil.assertMainThread();

		List<IRecipeHandler<Object>> recipeHandlers1 = getRecipeHandlers(recipe.getClass());
		for (IRecipeHandler<Object> recipeHandler : recipeHandlers1) {
			String recipeCategoryUid = recipeHandler.getRecipeCategoryUid(recipe);
			removeRecipe(recipe, recipeCategoryUid);
		}
	}

	private <T> void removeRecipe(T recipe, String recipeCategoryUid) {
		IRecipeCategory recipeCategory = recipeCategoriesMap.get(recipeCategoryUid);
		if (recipeCategory == null) {
			Log.get().error("No recipe category registered for recipeCategoryUid: {}", recipeCategoryUid);
			return;
		}

		try {
			IRecipeWrapper recipeWrapper = getRecipeWrapper(recipe, recipeCategory.getUid());
			if (recipeWrapper != null) {
				hideRecipe(recipeWrapper, recipeCategoryUid);
			}
		} catch (BrokenCraftingRecipeException e) {
			Log.get().error("Found a broken crafting recipe.", e);
		}
	}

	@Override
	@Deprecated
	public void removeRecipe(IRecipeWrapper recipe, String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipe, "recipe");
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		ErrorUtil.assertMainThread();

		hideRecipe(recipe, recipeCategoryUid);
	}

	@Override
	@Deprecated
	public void addSmeltingRecipe(List<ItemStack> inputs, ItemStack output) {
		ErrorUtil.checkNotEmpty(inputs, "inputs");
		ErrorUtil.checkNotEmpty(output, "output");

		SmeltingRecipe smeltingRecipe = new SmeltingRecipe(inputs, output);
		addRecipe(smeltingRecipe);
	}

	@Override
	@Deprecated
	public IRecipeWrapper createSmeltingRecipe(List<ItemStack> inputs, ItemStack output) {
		return Internal.getHelpers().getVanillaRecipeFactory().createSmeltingRecipe(inputs, output);
	}

	@Override
	@Deprecated
	public IRecipeWrapper createAnvilRecipe(ItemStack leftInput, List<ItemStack> rightInputs, List<ItemStack> outputs) {
		return Internal.getHelpers().getVanillaRecipeFactory().createAnvilRecipe(leftInput, rightInputs, outputs);
	}

	@Override
	@Deprecated
	public IRecipeWrapper createBrewingRecipe(List<ItemStack> ingredients, ItemStack potionInput, ItemStack potionOutput) {
		return Internal.getHelpers().getVanillaRecipeFactory().createBrewingRecipe(ingredients, potionInput, potionOutput);
	}

	@Override
	public List<IRecipeCategory> getRecipeCategories() {
		if (recipeCategoriesVisibleCache.isEmpty()) {
			for (IRecipeCategory<?> recipeCategory : this.recipeCategories) {
				if (isCategoryVisible(recipeCategory)) {
					recipeCategoriesVisibleCache.add(recipeCategory);
				}
			}
		}
		return recipeCategoriesVisibleCache;
	}

	private boolean isCategoryVisible(IRecipeCategory<?> recipeCategory) {
		if (hiddenRecipeCategoryUids.contains(recipeCategory.getUid())) {
			return false;
		}
		List<Object> allCatalysts = getRecipeCatalysts(recipeCategory, true);
		if (!allCatalysts.isEmpty()) {
			List<Object> visibleCatalysts = getRecipeCatalysts(recipeCategory, false);
			if (visibleCatalysts.isEmpty()) {
				return false;
			}
		}
		return !getRecipeWrappers(recipeCategory).isEmpty();
	}

	@Override
	public List<IRecipeCategory> getRecipeCategories(List<String> recipeCategoryUids) {
		ErrorUtil.checkNotNull(recipeCategoryUids, "recipeCategoryUids");

		List<IRecipeCategory> categories = new ArrayList<>();
		for (String recipeCategoryUid : recipeCategoryUids) {
			IRecipeCategory<?> recipeCategory = recipeCategoriesMap.get(recipeCategoryUid);
			if (recipeCategory != null && getRecipeCategories().contains(recipeCategory)) {
				categories.add(recipeCategory);
			}
		}
		Comparator<IRecipeCategory> comparator = Comparator.comparing(IRecipeCategory::getUid, recipeCategoryComparator);
		categories.sort(comparator);
		return Collections.unmodifiableList(categories);
	}

	@Deprecated
	@Nullable
	@Override
	public <T> IRecipeHandler<T> getRecipeHandler(Class<? extends T> recipeClass) {
		return getRecipeHandler(recipeClass, null);
	}

	@Nullable
	@Override
	public IRecipeWrapper getRecipeWrapper(Object recipe, String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipe, "recipe");
		ErrorUtil.checkNotEmpty(recipeCategoryUid, "recipeCategoryUid");
		return getRecipeWrapper(recipe, recipe.getClass(), recipeCategoryUid);
	}

	@Nullable
	private <T> IRecipeWrapper getRecipeWrapper(T recipe, Class<? extends T> recipeClass, String recipeCategoryUid) {
		IRecipeWrapper recipeWrapper = wrapperMaps.get(recipeCategoryUid, recipe);
		if (recipeWrapper != null) {
			return recipeWrapper;
		}

		IRecipeHandler<T> recipeHandler = getRecipeHandler(recipeClass, recipeCategoryUid);
		if (recipeHandler != null) {
			try {
				if (!recipeHandler.isRecipeValid(recipe)) {
					return null;
				}
			} catch (RuntimeException | LinkageError e) {
				Log.get().error("Recipe check crashed", e);
				return null;
			}

			try {
				recipeWrapper = recipeHandler.getRecipeWrapper(recipe);
				wrapperMaps.put(recipeCategoryUid, recipe, recipeWrapper);
				return recipeWrapper;
			} catch (RuntimeException | LinkageError e) {
				logBrokenRecipeHandler(recipe, recipeHandler, e);
				return null;
			}
		} else if (recipe instanceof IRecipeWrapper) {
			return (IRecipeWrapper) recipe;
		} else {
			return null;
		}
	}

	@Nullable
	private <T> IRecipeHandler<T> getRecipeHandler(final Class<? extends T> recipeClass, @Nullable String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipeClass, "recipeClass");

		ImmutableCollection<IRecipeHandler> recipeHandlers;

		if (recipeCategoryUid != null) {
			recipeHandlers = this.recipeHandlers.get(recipeCategoryUid);
		} else {
			recipeHandlers = this.recipeHandlers.values();
		}

		List<IRecipeHandler<T>> assignableHandlers = new ArrayList<>();
		IRecipeHandler<T> exactRecipeHandler = getAssignableRecipeHandler(recipeClass, recipeHandlers, assignableHandlers);
		if (exactRecipeHandler != null) {
			return exactRecipeHandler;
		}
		exactRecipeHandler = getAssignableRecipeHandler(recipeClass, unsortedRecipeHandlers, assignableHandlers);
		if (exactRecipeHandler != null) {
			return exactRecipeHandler;
		}

		if (assignableHandlers.isEmpty()) {
			return null;
		}
		if (assignableHandlers.size() == 1) {
			return assignableHandlers.get(0);
		}

		// try super classes to get closest match
		Class<?> superClass = recipeClass;
		while (!Object.class.equals(superClass)) {
			superClass = superClass.getSuperclass();
			for (IRecipeHandler<?> recipeHandler : assignableHandlers) {
				if (recipeHandler.getRecipeClass().equals(superClass)) {
					// noinspection unchecked
					return (IRecipeHandler<T>) recipeHandler;
				}
			}
		}

		List<Class<?>> assignableClasses = assignableHandlers.stream()
			.map(IRecipeHandler::getRecipeClass)
			.collect(Collectors.toList());
		Log.get().warn("Found multiple matching recipe handlers for {}: {}", recipeClass, assignableClasses);
		return assignableHandlers.get(0);
	}

	@Nullable
	private static <T> IRecipeHandler<T> getAssignableRecipeHandler(
		Class<? extends T> recipeClass,
		Iterable<IRecipeHandler> recipeHandlers,
		List<IRecipeHandler<T>> assignableHandlers
	) {
		for (IRecipeHandler<?> recipeHandler : recipeHandlers) {
			Class<?> handlerRecipeClass = recipeHandler.getRecipeClass();
			if (handlerRecipeClass.isAssignableFrom(recipeClass)) {
				// noinspection unchecked
				IRecipeHandler<T> assignableRecipeHandler = (IRecipeHandler<T>) recipeHandler;
				if (handlerRecipeClass.equals(recipeClass)) {
					return assignableRecipeHandler;
				}
				// remove any handlers that are super of this one
				assignableHandlers.removeIf(handler -> handler.getRecipeClass().isAssignableFrom(handlerRecipeClass));
				// only add this if it's not a super class of an another assignable handler
				if (assignableHandlers.stream().noneMatch(handler -> handlerRecipeClass.isAssignableFrom(handler.getRecipeClass()))) {
					assignableHandlers.add(assignableRecipeHandler);
				}
			}
		}
		return null;
	}

	@Deprecated
	private <T> List<IRecipeHandler<T>> getRecipeHandlers(Class<? extends T> recipeClass) {
		ErrorUtil.checkNotNull(recipeClass, "recipeClass");

		List<IRecipeHandler<T>> recipeHandlers = new ArrayList<>();

		ImmutableCollection<IRecipeHandler> allRecipeHandlers = this.recipeHandlers.values();

		// first try to find the exact handler for this recipeClass
		for (IRecipeHandler<?> recipeHandler : allRecipeHandlers) {
			if (recipeHandler.getRecipeClass().equals(recipeClass)) {
				// noinspection unchecked
				recipeHandlers.add((IRecipeHandler<T>) recipeHandler);
			}
		}
		for (IRecipeHandler<?> recipeHandler : unsortedRecipeHandlers) {
			if (recipeHandler.getRecipeClass().equals(recipeClass)) {
				// noinspection unchecked
				recipeHandlers.add((IRecipeHandler<T>) recipeHandler);
			}
		}

		// fall back on any handler that can accept this recipeClass
		for (IRecipeHandler<?> recipeHandler : allRecipeHandlers) {
			if (recipeHandler.getRecipeClass().isAssignableFrom(recipeClass)) {
				// noinspection unchecked
				recipeHandlers.add((IRecipeHandler<T>) recipeHandler);
			}
		}
		for (IRecipeHandler<?> recipeHandler : unsortedRecipeHandlers) {
			if (recipeHandler.getRecipeClass().isAssignableFrom(recipeClass)) {
				// noinspection unchecked
				recipeHandlers.add((IRecipeHandler<T>) recipeHandler);
			}
		}

		return recipeHandlers;
	}

	@Nullable
	public RecipeClickableArea getRecipeClickableArea(GuiContainer gui, int mouseX, int mouseY) {
		ImmutableCollection<RecipeClickableArea> recipeClickableAreas = recipeClickableAreasMap.get(gui.getClass());
		for (RecipeClickableArea recipeClickableArea : recipeClickableAreas) {
			if (recipeClickableArea.checkHover(mouseX, mouseY)) {
				return recipeClickableArea;
			}
		}
		return null;
	}

	@Override
	public <V> List<IRecipeCategory> getRecipeCategories(IFocus<V> focus) {
		focus = Focus.check(focus);

		List<String> allRecipeCategoryUids = new ArrayList<>();
		for (IRecipeRegistryPlugin plugin : this.plugins) {
			List<String> recipeCategoryUids = plugin.getRecipeCategoryUids(focus);
			for (String recipeCategoryUid : recipeCategoryUids) {
				if (!allRecipeCategoryUids.contains(recipeCategoryUid)) {
					if (hiddenRecipes.containsKey(recipeCategoryUid)) {
						IRecipeCategory<?> recipeCategory = getRecipeCategory(recipeCategoryUid);
						if (recipeCategory != null) {
							List<?> recipeWrappers = getRecipeWrappers(recipeCategory, focus);
							if (!recipeWrappers.isEmpty()) {
								allRecipeCategoryUids.add(recipeCategoryUid);
							}
						}
					} else {
						allRecipeCategoryUids.add(recipeCategoryUid);
					}
				}
			}
		}

		return getRecipeCategories(allRecipeCategoryUids);
	}

	@Override
	public <T extends IRecipeWrapper, V> List<T> getRecipeWrappers(IRecipeCategory<T> recipeCategory, IFocus<V> focus) {
		ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");
		focus = Focus.check(focus);

		List<T> allRecipeWrappers = new ArrayList<>();
		for (IRecipeRegistryPlugin plugin : this.plugins) {
			List<T> recipeWrappers = plugin.getRecipeWrappers(recipeCategory, focus);
			allRecipeWrappers.addAll(recipeWrappers);
		}

		@SuppressWarnings("unchecked")
		Set<T> hidden = (Set<T>) hiddenRecipes.get(recipeCategory.getUid());
		allRecipeWrappers.removeAll(hidden);

		allRecipeWrappers = new ArrayList<>(new LinkedHashSet<>(allRecipeWrappers));

		return allRecipeWrappers;
	}

	@Override
	public <T extends IRecipeWrapper> List<T> getRecipeWrappers(IRecipeCategory<T> recipeCategory) {
		ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");

		List<T> allRecipeWrappers = new ArrayList<>();
		for (IRecipeRegistryPlugin plugin : this.plugins) {
			List<T> recipeWrappers = plugin.getRecipeWrappers(recipeCategory);
			allRecipeWrappers.addAll(recipeWrappers);
		}

		@SuppressWarnings("unchecked")
		Set<T> hidden = (Set<T>) hiddenRecipes.get(recipeCategory.getUid());
		allRecipeWrappers.removeAll(hidden);

		allRecipeWrappers = new ArrayList<>(new LinkedHashSet<>(allRecipeWrappers));

		return allRecipeWrappers;
	}

	@Override
	@Deprecated
	public List<ItemStack> getCraftingItems(IRecipeCategory recipeCategory, @Nullable IFocus focus) {
		if (focus != null) {
			//noinspection unchecked
			focus = Focus.check(focus);
		}
		List<ItemStack> craftingItems = getCraftingItems(recipeCategory);

		if (focus != null && focus.getMode() == IFocus.Mode.INPUT) {
			Object ingredient = focus.getValue();
			if (ingredient instanceof ItemStack) {
				ItemStack itemStack = (ItemStack) ingredient;
				IIngredientHelper<ItemStack> ingredientHelper = ingredientRegistry.getIngredientHelper(VanillaTypes.ITEM);
				ItemStack matchingStack = ingredientHelper.getMatch(craftingItems, itemStack);
				if (matchingStack != null) {
					return Collections.singletonList(matchingStack);
				}
			}
		}
		return craftingItems;
	}

	@Override
	@Deprecated
	public List<ItemStack> getCraftingItems(IRecipeCategory recipeCategory) {
		ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");
		List<Object> objects = getRecipeCatalysts(recipeCategory);
		List<ItemStack> itemStacks = new ArrayList<>();
		for (Object object : objects) {
			if (object instanceof ItemStack) {
				itemStacks.add((ItemStack) object);
			}
		}
		return Collections.unmodifiableList(itemStacks);
	}

	public List<Object> getRecipeCatalysts(IRecipeCategory recipeCategory, boolean includeHidden) {
		ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");
		ImmutableList<Object> catalysts = recipeCatalysts.get(recipeCategory);
		if (includeHidden) {
			return catalysts;
		}
		List<Object> visibleCatalysts = new ArrayList<>();
		IngredientFilter ingredientFilter = Internal.getIngredientFilter();
		for (Object catalyst : catalysts) {
			if (ingredientRegistry.isIngredientVisible(catalyst, ingredientFilter)) {
				visibleCatalysts.add(catalyst);
			}
		}
		return visibleCatalysts;
	}

	@Override
	public List<Object> getRecipeCatalysts(IRecipeCategory recipeCategory) {
		return getRecipeCatalysts(recipeCategory, false);
	}

	@Override
	@Nullable
	public IRecipeTransferHandler getRecipeTransferHandler(Container container, IRecipeCategory recipeCategory) {
		ErrorUtil.checkNotNull(container, "container");
		ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");

		Class<? extends Container> containerClass = container.getClass();
		IRecipeTransferHandler recipeTransferHandler = recipeTransferHandlers.get(containerClass, recipeCategory.getUid());
		if (recipeTransferHandler != null) {
			return recipeTransferHandler;
		}

		return recipeTransferHandlers.get(containerClass, Constants.UNIVERSAL_RECIPE_TRANSFER_UID);
	}

	@Override
	public <T extends IRecipeWrapper> IRecipeLayoutDrawable createRecipeLayoutDrawable(IRecipeCategory<T> recipeCategory, T recipeWrapper, IFocus<?> focus) {
		focus = Focus.check(focus);
		RecipeLayout recipeLayout = RecipeLayout.create(-1, recipeCategory, recipeWrapper, focus, 0, 0);
		Preconditions.checkNotNull(recipeLayout, "Recipe layout crashed during creation, see log.");
		return recipeLayout;
	}

	@Override
	public void hideRecipe(IRecipeWrapper recipe, String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipe, "recipe");
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		ErrorUtil.assertMainThread();
		hiddenRecipes.put(recipeCategoryUid, recipe);
		recipeCategoriesVisibleCache.clear();
	}

	@Override
	public void unhideRecipe(IRecipeWrapper recipe, String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipe, "recipe");
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		ErrorUtil.assertMainThread();
		hiddenRecipes.remove(recipeCategoryUid, recipe);
		recipeCategoriesVisibleCache.clear();
	}

	@Override
	public void hideRecipeCategory(String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		ErrorUtil.assertMainThread();
		IRecipeCategory recipeCategory = recipeCategoriesMap.get(recipeCategoryUid);
		if (recipeCategory == null) {
			throw new IllegalArgumentException("Unknown recipe category: " + recipeCategoryUid);
		}
		hiddenRecipeCategoryUids.add(recipeCategoryUid);
		recipeCategoriesVisibleCache.remove(recipeCategory);
	}

	@Override
	public void unhideRecipeCategory(String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		ErrorUtil.assertMainThread();
		if (!recipeCategoriesMap.containsKey(recipeCategoryUid)) {
			throw new IllegalArgumentException("Unknown recipe category: " + recipeCategoryUid);
		}
		hiddenRecipeCategoryUids.remove(recipeCategoryUid);
		recipeCategoriesVisibleCache.clear();
	}

	@Nullable
	public IRecipeWrapper getRecipeById(long id, IRecipeCategory recipeCategory) {
		Long2ObjectMap<IRecipeWrapper> wrappers = recipeWrappersByCategory.get(recipeCategory);
		return wrappers == null ? null : wrappers.get(id);
	}

	public long getRecipeId(IRecipeWrapper recipe) {
		return recipeIds.getLong(recipe);
	}

	@Override
	@Deprecated
	public void hideRecipe(IRecipeWrapper recipe) {
		hideRecipe(recipe, VanillaRecipeCategoryUid.CRAFTING);
	}

	@Override
	@Deprecated
	public void unhideRecipe(IRecipeWrapper recipe) {
		unhideRecipe(recipe, VanillaRecipeCategoryUid.CRAFTING);
	}
}
