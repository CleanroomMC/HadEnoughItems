package mezz.jei.ingredients;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.config.Config;

public class IngredientBlacklistInternal {
	private final Set<String> ingredientBlacklist = Collections.synchronizedSet(new ObjectOpenHashSet<>());
	private final Set<String> runtimeIngredientBlacklist = Collections.synchronizedSet(new ObjectOpenHashSet<>());

	public <V> void addIngredientToBlacklist(V ingredient, IIngredientHelper<V> ingredientHelper) {
		String uniqueName = ingredientHelper.getUniqueId(ingredient);
		ingredientBlacklist.add(uniqueName);
	}

	public <V> void removeIngredientFromBlacklist(V ingredient, IIngredientHelper<V> ingredientHelper) {
		String uniqueName = ingredientHelper.getUniqueId(ingredient);
		ingredientBlacklist.remove(uniqueName);
	}

	public <V> void addIngredientToRuntimeBlacklist(V ingredient, IIngredientHelper<V> ingredientHelper) {
		String uniqueName = ingredientHelper.getUniqueId(ingredient);
		runtimeIngredientBlacklist.add(uniqueName);
	}

	public <V> void removeIngredientFromRuntimeBlacklist(V ingredient, IIngredientHelper<V> ingredientHelper) {
		String uniqueName = ingredientHelper.getUniqueId(ingredient);
		runtimeIngredientBlacklist.remove(uniqueName);
	}

	public <V> boolean isIngredientBlacklisted(V ingredient, IIngredientHelper<V> ingredientHelper) {
		return isIngredientBlacklistedByApiOrRuntime(ingredient, ingredientHelper) ||
			Config.isIngredientOnConfigBlacklist(ingredient, ingredientHelper);
	}

	public <V> boolean isIngredientBlacklistedByApi(V ingredient, IIngredientHelper<V> ingredientHelper) {
		List<String> uids = IngredientInformation.getUniqueIdsWithWildcard(ingredientHelper, ingredient);

		for (String uid : uids) {
			if (ingredientBlacklist.contains(uid)) {
				return true;
			}
		}

		return false;
	}

	public <V> boolean isIngredientBlacklistedByApiOrRuntime(V ingredient, IIngredientHelper<V> ingredientHelper) {
		List<String> uids = IngredientInformation.getUniqueIdsWithWildcard(ingredientHelper, ingredient);

		for (String uid : uids) {
			if (ingredientBlacklist.contains(uid) || runtimeIngredientBlacklist.contains(uid)) {
				return true;
			}
		}

		return false;
	}
}
