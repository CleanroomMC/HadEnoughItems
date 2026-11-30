package mezz.jei.search;

import mezz.jei.gui.ingredients.IIngredientListElement;
import net.minecraft.util.NonNullList;

import java.util.Collection;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public interface IElementSearch {

    void add(IIngredientListElement<?> ingredient);

    void addAll(NonNullList<IIngredientListElement> ingredients);

    Collection<IIngredientListElement<?>> getAllIngredients();

    Set<IIngredientListElement<?>> getSearchResults(TokenInfo tokenInfo);

    @SuppressWarnings("unused") // used for debugging
    void logStatistics();

    default CompletableFuture<Void> whenBuilt() {
        return CompletableFuture.completedFuture(null);
    }

    default void block() {
    }

    default void cancel() {
    }

}
