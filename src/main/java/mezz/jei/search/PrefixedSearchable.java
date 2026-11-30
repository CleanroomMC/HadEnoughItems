package mezz.jei.search;

import mezz.jei.config.Config;
import mezz.jei.api.search.ISearchIndex;
import mezz.jei.api.search.ISearchIndexBuilder;
import mezz.jei.gui.ingredients.IIngredientListElement;
import mezz.jei.util.LoggedTimer;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.ProgressManager;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;

/**
 * Indexes one prefix's strings. Submits fill the builder until {@link #build()} bakes it into the search index,
 * and go straight to the index afterwards.
 */
public class PrefixedSearchable implements ISearchable<IIngredientListElement<?>> {

    protected final ISearchIndexBuilder<IIngredientListElement<?>> searchIndexBuilder;
    protected final PrefixInfo prefixInfo;

    @Nullable
    protected volatile ISearchIndex<IIngredientListElement<?>> searchIndex;

    public PrefixedSearchable(ISearchIndexBuilder<IIngredientListElement<?>> searchIndexBuilder, PrefixInfo prefixInfo) {
        this.searchIndexBuilder = searchIndexBuilder;
        this.prefixInfo = prefixInfo;
    }

    @Nullable
    public ISearchIndex<IIngredientListElement<?>> getSearchIndex() {
        return searchIndex;
    }

    public Collection<String> getStrings(IIngredientListElement<?> element) {
        return prefixInfo.getStrings(element);
    }

    @Override
    public Config.SearchMode getMode() {
        return prefixInfo.getMode();
    }

    public void submit(IIngredientListElement<?> ingredient) {
        if (prefixInfo.getMode() == Config.SearchMode.DISABLED) {
            return;
        }
        ISearchIndex<IIngredientListElement<?>> index = this.searchIndex;
        for (String string : prefixInfo.getStrings(ingredient)) {
            if (index == null) {
                searchIndexBuilder.put(string, ingredient);
            } else {
                index.put(string, ingredient);
            }
        }
    }

    /**
     * Indexes and builds at once when nothing is built yet, otherwise adds the ingredients to the built index.
     */
    public void submitAll(NonNullList<IIngredientListElement> ingredients) {
        if (prefixInfo.getMode() == Config.SearchMode.DISABLED) {
            return;
        }
        if (this.searchIndex == null) {
            LoggedTimer timer = new LoggedTimer();
            timer.start("Building [" + prefixInfo.getDesc() + "] search index");
            ProgressManager.ProgressBar progressBar = null;
            if (!Config.skipShowingProgressBar()) {
                long modNameCount = ingredients.stream()
                        .map(IIngredientListElement::getModNameForSorting)
                        .distinct()
                        .count();
                progressBar = ProgressManager.push("Indexing ingredients", (int) modNameCount);
            }
            String currentModName = null;
            for (IIngredientListElement ingredient : ingredients) {
                String modName = ingredient.getModNameForSorting();
                if (progressBar != null && !Objects.equals(currentModName, modName)) {
                    currentModName = modName;
                    progressBar.step(modName);
                }
                submit(ingredient);
            }
            if (progressBar != null) {
                ProgressManager.pop(progressBar);
            }
            build();
            timer.stop();
        } else {
            ProgressManager.ProgressBar progressBar = ProgressManager.push("Adding ingredients at runtime", ingredients.size());
            for (IIngredientListElement ingredient : ingredients) {
                progressBar.step(ingredient.getDisplayName());
                submit(ingredient);
            }
            ProgressManager.pop(progressBar);
        }
    }

    /**
     * Completes everything still pending on the calling thread and builds the index. Called on the client thread,
     * once no other thread is building.
     */
    public void finish() {
        build();
    }

    /**
     * Stops any work still pending, for a search that is being replaced.
     */
    public void cancel() {
    }

    @Override
    public void getSearchResults(String token, Set<IIngredientListElement<?>> results) {
        ISearchIndex<IIngredientListElement<?>> index = this.searchIndex;
        if (index != null) {
            index.getSearchResults(token, results);
        }
    }

    @Override
    public void getAllElements(Set<IIngredientListElement<?>> results) {
        ISearchIndex<IIngredientListElement<?>> index = this.searchIndex;
        if (index != null) {
            index.getAllElements(results);
        }
    }

    protected void build() {
        if (this.searchIndex == null) {
            this.searchIndex = this.searchIndexBuilder.build();
        }
    }

}
