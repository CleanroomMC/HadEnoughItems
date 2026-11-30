package mezz.jei.startup;

import java.util.*;
import java.util.stream.Stream;

import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import mezz.jei.config.Config;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.item.ItemStack;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableTable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import mezz.jei.api.gui.IGhostIngredientHandler;
import mezz.jei.api.gui.IGlobalGuiHandler;
import mezz.jei.api.gui.IGuiScreenHandler;
import mezz.jei.api.gui.ISlotIngredientProvider;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.recipe.IRecipeHandler;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import mezz.jei.api.recipe.VanillaRecipeCategoryUid;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import mezz.jei.collect.ListMultiMap;
import mezz.jei.collect.SetMultiMap;
import mezz.jei.gui.recipes.RecipeClickableArea;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.plugins.jei.info.IngredientInfoRecipe;
import mezz.jei.plugins.vanilla.anvil.AnvilRecipeWrapper;
import mezz.jei.recipes.RecipeRegistry;
import mezz.jei.recipes.RecipeTransferRegistry;
import mezz.jei.runtime.JeiHelpers;
import mezz.jei.util.ErrorUtil;
import mezz.jei.util.Log;

public class ModRegistry implements IModRegistry, IRecipeCategoryRegistration {
	private final JeiHelpers jeiHelpers;
	private final IIngredientRegistry ingredientRegistry;
	private final List<IRecipeCategory> recipeCategories = new ArrayList<>();
	private final Set<String> recipeCategoryUids = new ObjectOpenHashSet<>();
	@Deprecated
	private final List<IRecipeHandler> unsortedRecipeHandlers = new ArrayList<>();
	private final ListMultiMap<String, IRecipeHandler> recipeHandlers;
	private final SetMultiMap<String, Class> recipeHandlerClasses = new SetMultiMap<>();
	private final List<IAdvancedGuiHandler<?>> advancedGuiHandlers = new ArrayList<>();
	private final List<IGlobalGuiHandler> globalGuiHandlers = new ArrayList<>();
	private final Map<Class, IGuiScreenHandler> guiScreenHandlers = new Reference2ObjectOpenHashMap<>();
	private final Map<Class, IGhostIngredientHandler> ghostIngredientHandlers = new Reference2ObjectOpenHashMap<>();
	private final Map<Class, ISlotIngredientProvider> slotIngredientProviders = new Reference2ObjectOpenHashMap<>();
	@Deprecated
	private final List<Object> unsortedRecipes = new ArrayList<>();
	private final ListMultiMap<String, Object> recipes;
	private final RecipeTransferRegistry recipeTransferRegistry;
	private final ListMultiMap<Class<? extends GuiContainer>, RecipeClickableArea> recipeClickableAreas = new ListMultiMap<>();
	private final ListMultiMap<String, Object> recipeCatalysts = new ListMultiMap<>(new Object2ObjectLinkedOpenHashMap<>(), ArrayList::new);
	private final List<IRecipeRegistryPlugin> recipeRegistryPlugins = new ArrayList<>();

	public ModRegistry(JeiHelpers jeiHelpers, IIngredientRegistry ingredientRegistry) {
		this(jeiHelpers, ingredientRegistry, false);
	}

	private ModRegistry(JeiHelpers jeiHelpers, IIngredientRegistry ingredientRegistry, boolean pluginRegistry) {
		this.jeiHelpers = jeiHelpers;
		this.ingredientRegistry = ingredientRegistry;
		this.recipeTransferRegistry = new RecipeTransferRegistry(jeiHelpers.getStackHelper(), jeiHelpers.recipeTransferHandlerHelper());
		this.recipeHandlers = pluginRegistry ? new ListMultiMap<>(new Object2ObjectLinkedOpenHashMap<>(), ArrayList::new) : new ListMultiMap<>();
		this.recipes = pluginRegistry ? new ListMultiMap<>(new Object2ObjectLinkedOpenHashMap<>(), ArrayList::new) : new ListMultiMap<>();
	}

	ModRegistry createPluginRegistry() {
		ModRegistry registry = new ModRegistry(jeiHelpers, ingredientRegistry, true);
		registry.recipeCategoryUids.addAll(recipeCategoryUids);
		return registry;
	}

	void mergePluginRegistry(ModRegistry registry) {
		if (!registry.recipeCategories.isEmpty()) {
			addRecipeCategories(registry.recipeCategories.toArray(new IRecipeCategory[0]));
		}
		unsortedRecipeHandlers.addAll(registry.unsortedRecipeHandlers);
		for (Map.Entry<String, List<IRecipeHandler>> entry : registry.recipeHandlers.entrySet()) {
			String uid = entry.getKey();
			for (IRecipeHandler handler : entry.getValue()) {
				Class<?> recipeClass = handler.getRecipeClass();
				if (recipeHandlerClasses.put(uid, recipeClass)) {
					recipeHandlers.put(uid, handler);
				} else {
					Log.get().error("A Recipe Handler has already been registered for '{}': {}", uid, recipeClass.getName());
				}
			}
		}
		unsortedRecipes.addAll(registry.unsortedRecipes);
		for (Map.Entry<String, List<Object>> entry : registry.recipes.entrySet()) {
			recipes.put(entry.getKey(), entry.getValue());
		}
		for (Map.Entry<String, List<Object>> entry : registry.recipeCatalysts.entrySet()) {
			recipeCatalysts.put(entry.getKey(), entry.getValue());
		}
		for (Map.Entry<Class<? extends GuiContainer>, List<RecipeClickableArea>> entry : registry.recipeClickableAreas.entrySet()) {
			recipeClickableAreas.put(entry.getKey(), entry.getValue());
		}
		recipeTransferRegistry.mergeFrom(registry.recipeTransferRegistry);
		recipeRegistryPlugins.addAll(registry.recipeRegistryPlugins);
		advancedGuiHandlers.addAll(registry.advancedGuiHandlers);
		globalGuiHandlers.addAll(registry.globalGuiHandlers);
		guiScreenHandlers.putAll(registry.guiScreenHandlers);
		ghostIngredientHandlers.putAll(registry.ghostIngredientHandlers);
		slotIngredientProviders.putAll(registry.slotIngredientProviders);
	}

	@Override
	public IJeiHelpers getJeiHelpers() {
		return jeiHelpers;
	}

	@Override
	public IIngredientRegistry getIngredientRegistry() {
		return ingredientRegistry;
	}

	@Override
	@Deprecated
	public void addRecipeCategories(IRecipeCategory... recipeCategories) {
		ErrorUtil.checkNotEmpty(recipeCategories, "recipeCategories");

		for (IRecipeCategory recipeCategory : recipeCategories) {
			String uid = recipeCategory.getUid();
			Preconditions.checkNotNull(uid, "Recipe category UID cannot be null %s", recipeCategory);
			if (Config.isRecipeCategoryDisabled(uid)) {
				Log.get().info("Skipping disabled recipe category {}", uid);
				continue;
			}
			if (!recipeCategoryUids.add(uid)) {
				throw new IllegalArgumentException("A RecipeCategory with UID \"" + uid + "\" has already been registered.");
			}
			this.recipeCategories.add(recipeCategory);
		}
	}

	@Override
	@Deprecated
	public void addRecipeHandlers(IRecipeHandler... recipeHandlers) {
		ErrorUtil.checkNotEmpty(recipeHandlers, "recipeHandlers");

		for (IRecipeHandler recipeHandler : recipeHandlers) {
			Class recipeClass = recipeHandler.getRecipeClass();
			Preconditions.checkNotNull(recipeClass);
			Preconditions.checkArgument(!recipeClass.equals(Object.class), "Recipe handlers must handle a specific class, not Object.class");
			this.unsortedRecipeHandlers.add(recipeHandler);
		}
	}

	@Override
	@Deprecated
	public void addRecipes(Collection recipes) {
		ErrorUtil.checkNotNull(recipes, "recipes");

		this.unsortedRecipes.addAll(recipes);
	}

	/**
	 * TODO: crash when there is no recipe category registered for recipeCategoryUid
	 * when {@link mezz.jei.api.IModRegistry#addRecipeCategories(IRecipeCategory[])} is removed
	 */
	@Override
	public void addRecipes(Collection<?> recipes, String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipes, "recipes");
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		if (Config.isRecipeCategoryDisabled(recipeCategoryUid)) {
			return;
		}
//		Preconditions.checkArgument(this.recipeCategoryUids.contains(recipeCategoryUid), "No recipe category has been registered for recipeCategoryUid %s", recipeCategoryUid);
		if (!this.recipeCategoryUids.contains(recipeCategoryUid)) {
			Log.get().warn("No recipe category has been registered for recipeCategoryUid {}", recipeCategoryUid);
		}

		for (Object recipe : recipes) {
			ErrorUtil.checkNotNull(recipe, "recipe");
			this.recipes.put(recipeCategoryUid, recipe);
		}
	}

	@Override
	public <T> void handleRecipes(final Class<T> recipeClass, final IRecipeWrapperFactory<T> recipeWrapperFactory, final String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipeClass, "recipeClass");
		Preconditions.checkArgument(!recipeClass.equals(Object.class), "Recipe handlers must handle a specific class, not Object.class");
		ErrorUtil.checkNotNull(recipeWrapperFactory, "recipeWrapperFactory");
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		if (Config.isRecipeCategoryDisabled(recipeCategoryUid)) {
			return;
		}

		IRecipeHandler<T> recipeHandler = new IRecipeHandler<T>() {
			@Override
			public Class<T> getRecipeClass() {
				return recipeClass;
			}

			@Override
			public String getRecipeCategoryUid(T recipe) {
				return recipeCategoryUid;
			}

			@Override
			public IRecipeWrapper getRecipeWrapper(T recipe) {
				return recipeWrapperFactory.getRecipeWrapper(recipe);
			}

			@Override
			public boolean isRecipeValid(T recipe) {
				return true;
			}
		};

		if (this.recipeHandlerClasses.contains(recipeCategoryUid, recipeClass)) {
			// TODO 1.13: throw exception
			Log.get().error("A Recipe Handler has already been registered for '{}': {}", recipeCategoryUid, recipeClass.getName());
		} else {
			this.recipeHandlerClasses.put(recipeCategoryUid, recipeClass);
			this.recipeHandlers.put(recipeCategoryUid, recipeHandler);
		}
	}

	@Override
	public void addRecipeClickArea(Class<? extends GuiContainer> guiContainerClass, int xPos, int yPos, int width, int height, String... recipeCategoryUids) {
		ErrorUtil.checkNotNull(guiContainerClass, "guiContainerClass");
		ErrorUtil.checkNotEmpty(recipeCategoryUids, "recipeCategoryUids");

		List<String> enabledCategoryUids = new ArrayList<>();
		for (String recipeCategoryUid : recipeCategoryUids) {
			ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
			if (!Config.isRecipeCategoryDisabled(recipeCategoryUid)) {
				enabledCategoryUids.add(recipeCategoryUid);
			}
		}
		if (enabledCategoryUids.isEmpty()) {
			return;
		}
		RecipeClickableArea recipeClickableArea = new RecipeClickableArea(yPos, yPos + height, xPos, xPos + width, enabledCategoryUids.toArray(new String[0]));
		this.recipeClickableAreas.put(guiContainerClass, recipeClickableArea);
	}

	@Override
	public void addRecipeCatalyst(Object catalystIngredient, String... recipeCategoryUids) {
		ErrorUtil.checkNotNull(catalystIngredient, "catalystIngredient");
		ErrorUtil.checkNotEmpty(recipeCategoryUids, "recipeCategoryUids");
		for (String recipeCategoryUid : recipeCategoryUids) {
			ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		}

		try {
			IIngredientHelper<Object> helper = ingredientRegistry.getIngredientHelper(catalystIngredient);
			if (!helper.isValidIngredient(catalystIngredient) || !helper.isIngredientOnServer(catalystIngredient)) {
				Log.get().warn("Skipping unavailable recipe catalyst of type {}", catalystIngredient.getClass().getName());
				return;
			}
		} catch (RuntimeException | LinkageError e) {
			Log.get().warn("Skipping broken recipe catalyst of type {}", catalystIngredient.getClass().getName(), e);
			return;
		}

		for (String recipeCategoryUid : recipeCategoryUids) {
			if (!Config.isRecipeCategoryDisabled(recipeCategoryUid)) {
				this.recipeCatalysts.put(recipeCategoryUid, catalystIngredient);
			}
		}
	}

	@Override
	@Deprecated
	public void addRecipeCategoryCraftingItem(ItemStack craftingItem, String... recipeCategoryUids) {
		addRecipeCatalyst(craftingItem, recipeCategoryUids);
	}

	@Override
	public void addAdvancedGuiHandlers(IAdvancedGuiHandler<?>... advancedGuiHandlers) {
		ErrorUtil.checkNotEmpty(advancedGuiHandlers, "advancedGuiHandlers");

		Collections.addAll(this.advancedGuiHandlers, advancedGuiHandlers);
	}

	@Override
	public void addGlobalGuiHandlers(IGlobalGuiHandler... globalGuiHandlers) {
		ErrorUtil.checkNotEmpty(globalGuiHandlers, "globalGuiHandlers");
		Collections.addAll(this.globalGuiHandlers, globalGuiHandlers);
	}

	@Override
	public <T extends GuiScreen> void addGuiScreenHandler(Class<T> guiClass, IGuiScreenHandler<T> handler) {
		ErrorUtil.checkNotNull(guiClass, "guiClass");
		Preconditions.checkArgument(GuiScreen.class.isAssignableFrom(guiClass), "guiClass must inherit from GuiScreen");
		Preconditions.checkArgument(!GuiScreen.class.equals(guiClass), "you cannot add a handler for GuiScreen, only a subclass.");
		ErrorUtil.checkNotNull(handler, "guiScreenHandler");
		this.guiScreenHandlers.put(guiClass, handler);
	}

	private static final List<Class<? extends GuiScreen>> ghostIngredientGuiBlacklist = ImmutableList.of(
		GuiScreen.class, GuiInventory.class, GuiContainerCreative.class
	);

	@Override
	public <T extends GuiScreen> void addGhostIngredientHandler(Class<T> guiClass, IGhostIngredientHandler<T> handler) {
		ErrorUtil.checkNotNull(guiClass, "guiClass");
		Preconditions.checkArgument(GuiScreen.class.isAssignableFrom(guiClass), "guiClass must inherit from GuiScreen");
		Preconditions.checkArgument(!ghostIngredientGuiBlacklist.contains(guiClass), "you cannot add a ghost ingredient handler for the following Guis, it would interfere with using HEI: %s", ghostIngredientGuiBlacklist);
		ErrorUtil.checkNotNull(handler, "handler");
		this.ghostIngredientHandlers.put(guiClass, handler);
	}

	@Override
	public <T extends GuiContainer> void addSlotIngredientProvider(Class<T> guiClass, ISlotIngredientProvider<T> provider) {
		ErrorUtil.checkNotNull(guiClass, "guiClass");
		Preconditions.checkArgument(GuiContainer.class.isAssignableFrom(guiClass), "guiClass must inherit from GuiContainer");
		ErrorUtil.checkNotNull(provider, "provider");
		this.slotIngredientProviders.put(guiClass, provider);
	}

	@Override
	@Deprecated
	public void addDescription(List<ItemStack> itemStacks, String... descriptionKeys) {
		addIngredientInfo(itemStacks, VanillaTypes.ITEM, descriptionKeys);
	}

	@Override
	@Deprecated
	public void addDescription(ItemStack itemStack, String... descriptionKeys) {
		addIngredientInfo(itemStack, VanillaTypes.ITEM, descriptionKeys);
	}

	@Override
	public <T> void addIngredientInfo(T ingredient, IIngredientType<T> ingredientType, String... descriptionKeys) {
		ErrorUtil.checkIsValidIngredient(ingredient, "ingredient");
		ErrorUtil.checkNotNull(ingredientType, "ingredientType");
		ErrorUtil.checkNotEmpty(descriptionKeys, "descriptionKeys");

		addIngredientInfo(Collections.singletonList(ingredient), ingredientType, descriptionKeys);
	}

	@Override
	@Deprecated
	public <T> void addIngredientInfo(T ingredient, Class<? extends T> ingredientClass, String... descriptionKeys) {
		IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
		addIngredientInfo(ingredient, ingredientType, descriptionKeys);
	}

	@Override
	public <T> void addIngredientInfo(List<T> ingredients, IIngredientType<T> ingredientType, String... descriptionKeys) {
		ErrorUtil.checkNotEmpty(ingredients, "ingredients");
		for (Object ingredient : ingredients) {
			ErrorUtil.checkIsValidIngredient(ingredient, "ingredient");
		}
		ErrorUtil.checkNotEmpty(descriptionKeys, "descriptionKeys");

		IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
		List<IngredientInfoRecipe<T>> recipes = IngredientInfoRecipe.create(guiHelper, ingredients, ingredientType, descriptionKeys);
		addRecipes(recipes, VanillaRecipeCategoryUid.INFORMATION);
	}

	@Override
	@Deprecated
	public <T> void addIngredientInfo(List<T> ingredients, Class<? extends T> ingredientClass, String... descriptionKeys) {
		IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
		addIngredientInfo(ingredients, ingredientType, descriptionKeys);
	}

	@Override
	@Deprecated
	public void addAnvilRecipe(ItemStack leftInput, List<ItemStack> rightInputs, List<ItemStack> outputs) {
		ErrorUtil.checkNotEmpty(leftInput, "leftInput");
		ErrorUtil.checkNotEmpty(rightInputs, "rightInputs");
		ErrorUtil.checkNotEmpty(outputs, "outputs");
		Preconditions.checkArgument(rightInputs.size() == outputs.size(), "Input and output sizes must match.");

		AnvilRecipeWrapper anvilRecipeWrapper = new AnvilRecipeWrapper(ImmutableList.of(leftInput), rightInputs, outputs);
		addRecipes(Collections.singletonList(anvilRecipeWrapper), VanillaRecipeCategoryUid.ANVIL);
	}

	@Override
	public IRecipeTransferRegistry getRecipeTransferRegistry() {
		return recipeTransferRegistry;
	}

	@Override
	public void addRecipeRegistryPlugin(IRecipeRegistryPlugin recipeRegistryPlugin) {
		ErrorUtil.checkNotNull(recipeRegistryPlugin, "recipeRegistryPlugin");

		Log.get().info("Added recipe registry plugin: {}", recipeRegistryPlugin.getClass());
		recipeRegistryPlugins.add(recipeRegistryPlugin);
	}

	public List<IAdvancedGuiHandler<?>> getAdvancedGuiHandlers() {
		return advancedGuiHandlers;
	}

	public List<IGlobalGuiHandler> getGlobalGuiHandlers() {
		return globalGuiHandlers;
	}

	public Map<Class, IGuiScreenHandler> getGuiScreenHandlers() {
		return guiScreenHandlers;
	}

	public Map<Class, IGhostIngredientHandler> getGhostIngredientHandlers() {
		return ghostIngredientHandlers;
	}

	public Map<Class, ISlotIngredientProvider> getSlotIngredientProviders() {
		return slotIngredientProviders;
	}

	public RecipeRegistry createRecipeRegistry(IngredientRegistry ingredientRegistry) {
		if (!Config.categoryUidOrder().isEmpty()) {
			List<IRecipeCategory> orderedCategories = new ArrayList<>();
			ListMultiMap<String, Object> orderedRecipeCatalysts = new ListMultiMap<>(new Object2ObjectLinkedOpenHashMap<>(), ArrayList::new);

			for (String uid : Config.categoryUidOrder()) {
				Stream<IRecipeCategory> stream = recipeCategories.stream().filter(category -> category.getUid().equals(uid));
				Optional<IRecipeCategory> first = stream.findFirst();
				if (first.isPresent()) {
					IRecipeCategory category = first.get();
					orderedCategories.add(category);
					recipeCategories.remove(category);
					List<Object> catalysts = recipeCatalysts.get(uid);
					orderedRecipeCatalysts.put(uid, catalysts);
					recipeCatalysts.remove(uid);
				}
			}

			orderedRecipeCatalysts.putAll(recipeCatalysts);
			recipeCategories.addAll(0, orderedCategories);
			recipeCatalysts.clear();
			recipeCatalysts.putAll(orderedRecipeCatalysts);
		}

		ImmutableTable<Class, String, IRecipeTransferHandler> recipeTransferHandlers = recipeTransferRegistry.getRecipeTransferHandlers();
		return new RecipeRegistry(recipeCategories, unsortedRecipeHandlers, recipeHandlers, recipeTransferHandlers, unsortedRecipes, recipes, recipeClickableAreas, recipeCatalysts, ingredientRegistry, recipeRegistryPlugins);
	}
}
