package mezz.jei.recipes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.collect.ListMultiMap;
import mezz.jei.collect.Table;
import mezz.jei.ingredients.IngredientInformation;

/**
 * A RecipeMap efficiently links IRecipeWrappers, IRecipeCategory, and Ingredients.
 */
public class RecipeMap {
	private final Table<IRecipeCategory, String, List<IRecipeWrapper>> recipeWrapperTable = Table.hashBasedTable();
	private final ListMultiMap<String, String> categoryUidMap = new ListMultiMap<>();
	private final Ordering<String> recipeCategoryOrdering;
	private final IIngredientRegistry ingredientRegistry;

	public RecipeMap(final RecipeCategoryComparator recipeCategoryComparator, IIngredientRegistry ingredientRegistry) {
		this.recipeCategoryOrdering = Ordering.from(recipeCategoryComparator);
		this.ingredientRegistry = ingredientRegistry;
	}

	public <V> List<String> getRecipeCategories(V ingredient) {
		IIngredientHelper<V> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredient);

		Set<String> recipeCategories = new HashSet<>();

		for (String key : IngredientInformation.getUniqueIdsWithWildcard(ingredientHelper, ingredient)) {
			recipeCategories.addAll(categoryUidMap.get(key));
		}

		return recipeCategoryOrdering.immutableSortedCopy(recipeCategories);
	}

	public <V> void addRecipeCategory(IRecipeCategory recipeCategory, V ingredient, IIngredientHelper<V> ingredientHelper) {
		String key = ingredientHelper.getUniqueId(ingredient);
		addRecipeCategory(recipeCategory.getUid(), key);
	}

	private void addRecipeCategory(String recipeCategoryUid, String key) {
		List<String> recipeCategories = categoryUidMap.get(key);
		if (!recipeCategories.contains(recipeCategoryUid)) {
			recipeCategories.add(recipeCategoryUid);
		}
	}

	public <T extends IRecipeWrapper, V> ImmutableList<T> getRecipeWrappers(IRecipeCategory<T> recipeCategory, V ingredient) {
		IIngredientHelper<V> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredient);

		Map<String, List<IRecipeWrapper>> recipesForType = recipeWrapperTable.getRow(recipeCategory);

		ImmutableList.Builder<T> listBuilder = ImmutableList.builder();
		for (String key : IngredientInformation.getUniqueIdsWithWildcard(ingredientHelper, ingredient)) {
			@SuppressWarnings("unchecked")
			List<T> recipes = (List<T>) recipesForType.get(key);
			if (recipes != null) {
				listBuilder.addAll(recipes);
			}
		}
		return listBuilder.build();
	}

	public <T extends IRecipeWrapper> void addRecipe(T recipeWrapper, IRecipeCategory<T> recipeCategory, Map<IIngredientType, List> ingredientsByType) {
		for (Map.Entry<IIngredientType, List> entry : ingredientsByType.entrySet()) {
			if (entry != null) {
				//noinspection unchecked
				addRecipe(recipeWrapper, recipeCategory, entry.getKey(), entry.getValue());
			}
		}
	}

	/**
	 * Keeps the keys found before an ingredient fails, so a broken recipe is still indexed by its working ingredients.
	 */
	<V> void addRecipe(IRecipeWrapper recipeWrapper, IRecipeCategory recipeCategory, IIngredientType<V> ingredientType, List<V> ingredients) {
		List<String> keys = new ArrayList<>();
		try {
			collectKeys(ingredientType, ingredients, keys);
		} finally {
			addRecipe(recipeWrapper, recipeCategory, keys);
		}
	}

	/**
	 * Adds the unique ids of the ingredients and their subtypes to {@code keys}, once per id. Safe to call from any thread.
	 */
	<V> void collectKeys(IIngredientType<V> ingredientType, List<V> ingredients, List<String> keys) {
		IIngredientHelper<V> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
		List<V> expandedIngredients = ingredientHelper.expandSubtypes(ingredients);
		int count = expandedIngredients.size();
		if (count == 0) {
			return;
		}
		Set<String> uniqueIds = count <= 8 ? new ObjectArraySet<>(count) : new ObjectOpenHashSet<>(count);
		for (V ingredient : expandedIngredients) {
			if (ingredient != null) {
				String key = ingredientHelper.getUniqueId(ingredient);
				if (uniqueIds.add(key)) {
					keys.add(key);
				}
			}
		}
	}

	void addRecipe(IRecipeWrapper recipeWrapper, IRecipeCategory recipeCategory, List<String> keys) {
		if (keys.isEmpty()) {
			return;
		}
		Map<String, List<IRecipeWrapper>> wrappersByIngredient = recipeWrapperTable.getRow(recipeCategory);
		String recipeCategoryUid = recipeCategory.getUid();
		for (String key : keys) {
			wrappersByIngredient.computeIfAbsent(key, k -> new ArrayList<>()).add(recipeWrapper);
			addRecipeCategory(recipeCategoryUid, key);
		}
	}
}
