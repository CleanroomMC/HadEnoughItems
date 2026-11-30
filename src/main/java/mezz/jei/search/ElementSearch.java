package mezz.jei.search;

import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import mezz.jei.api.search.ISearchIndex;
import mezz.jei.api.search.ISearchIndexBuilder;
import mezz.jei.api.search.ISearchIndexBuilderFactory;
import mezz.jei.config.Config;
import mezz.jei.gui.ingredients.IIngredientListElement;
import mezz.jei.util.Log;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.relauncher.FMLLaunchHandler;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ElementSearch implements IElementSearch {

    private final Map<PrefixInfo, PrefixedSearchable> prefixedSearchables = new Reference2ObjectArrayMap<>();
    private final CombinedSearchables<IIngredientListElement<?>> combinedSearchables = new CombinedSearchables<>();
    private final IndexBuildQueue buildQueue;

    private boolean loggedStatistics = false;

    public ElementSearch(ISearchIndexBuilderFactory searchIndexBuilderFactory) {
        boolean async = Config.isSearchTreeBuildingAsync();
        if (Loader.isModLoaded("resourcehogs")) {
            // Too lazy to fix this, culmination of many bugs
            // SkyFactory players, go nag someone to fix Resource Hogs
            // https://github.com/CleanroomMC/HadEnoughItems/issues/141
            async = false;
        }
        this.buildQueue = new IndexBuildQueue(async);

        ISearchIndexBuilder<IIngredientListElement<?>> indexBuilder = PrefixInfo.NO_PREFIX.createIndexBuilder(searchIndexBuilderFactory);
        PrefixedSearchable searchable = new PrefixedSearchable(indexBuilder, PrefixInfo.NO_PREFIX);
        this.prefixedSearchables.put(PrefixInfo.NO_PREFIX, searchable);
        this.combinedSearchables.addSearchable(searchable);

        for (PrefixInfo prefixInfo : PrefixInfo.all()) {
            indexBuilder = prefixInfo.createIndexBuilder(searchIndexBuilderFactory);
            if (async && prefixInfo.isAsyncable()) {
                searchable = new AsyncPrefixedSearchable(indexBuilder, prefixInfo, buildQueue);
            } else if (Config.isBuildingSearchTreesOverTicks()) {
                searchable = new TickedPrefixedSearchable(indexBuilder, prefixInfo, buildQueue);
            } else {
                searchable = new PrefixedSearchable(indexBuilder, prefixInfo);
            }
            this.prefixedSearchables.put(prefixInfo, searchable);
            this.combinedSearchables.addSearchable(searchable);
        }
    }

    @Override
    public CompletableFuture<Void> whenBuilt() {
        return buildQueue.whenIdle();
    }

    @Override
    public void block() {
        buildQueue.finish();
        for (PrefixedSearchable prefixedSearchable : this.prefixedSearchables.values()) {
            prefixedSearchable.finish();
        }
        if (!this.loggedStatistics && FMLLaunchHandler.isDeobfuscatedEnvironment()) {
            this.loggedStatistics = true;
            this.logStatistics();
        }
    }

    @Override
    public void cancel() {
        buildQueue.cancel();
        for (PrefixedSearchable prefixedSearchable : this.prefixedSearchables.values()) {
            prefixedSearchable.cancel();
        }
    }

    @Override
    public Set<IIngredientListElement<?>> getSearchResults(TokenInfo tokenInfo) {
        String token = tokenInfo.token;
        if (token.isEmpty()) {
            return Collections.emptySet();
        }
        Set<IIngredientListElement<?>> results = new ReferenceOpenHashSet<>();
        PrefixInfo prefixInfo = tokenInfo.prefixInfo;
        if (prefixInfo == PrefixInfo.NO_PREFIX) {
            combinedSearchables.getSearchResults(token, results);
            return results;
        }
        final ISearchable<IIngredientListElement<?>> searchable = this.prefixedSearchables.get(prefixInfo);
        if (searchable == null || searchable.getMode() == Config.SearchMode.DISABLED) {
            combinedSearchables.getSearchResults(token, results);
            return results;
        }
        searchable.getSearchResults(token, results);
        return results;
    }

    @Override
    public void add(IIngredientListElement<?> ingredient) {
        for (PrefixedSearchable prefixedSearchable : this.prefixedSearchables.values()) {
            prefixedSearchable.submit(ingredient);
        }
    }

    @Override
    public void addAll(NonNullList<IIngredientListElement> ingredients) {
        for (PrefixedSearchable prefixedSearchable : this.prefixedSearchables.values()) {
            prefixedSearchable.submitAll(ingredients);
        }
    }

    @Override
    public Set<IIngredientListElement<?>> getAllIngredients() {
        Set<IIngredientListElement<?>> results = new ReferenceOpenHashSet<>();
        this.prefixedSearchables.get(PrefixInfo.NO_PREFIX).getAllElements(results);
        return results;
    }

    @Override
    public void logStatistics() {
        for (Map.Entry<PrefixInfo, PrefixedSearchable> entry : this.prefixedSearchables.entrySet()) {
            PrefixInfo prefixInfo = entry.getKey();
            if (prefixInfo.getMode() != Config.SearchMode.DISABLED) {
                ISearchIndex<IIngredientListElement<?>> index = entry.getValue().getSearchIndex();
                if (index == null) {
                    Log.get().info("ElementSearch {} Index Stats: not built yet", prefixInfo);
                    continue;
                }
                Log.get().info("ElementSearch {} Index Stats: {}", prefixInfo, index.statistics());
                if (index instanceof IPrintableSearchIndex) {
                    try {
                        FileWriter fileWriter = new FileWriter("GeneralizedSuffixTree-" + prefixInfo + ".dot");
                        try (PrintWriter out = new PrintWriter(fileWriter)) {
                            ((IPrintableSearchIndex<?>) index).printTree(out, false);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
