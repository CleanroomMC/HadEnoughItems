package mezz.jei.search;

import mezz.jei.config.Config;
import mezz.jei.gui.ingredients.IIngredientListElement;
import mezz.jei.api.search.ISearchIndexBuilder;
import mezz.jei.util.Log;
import mezz.jei.util.LoggedTimer;
import net.minecraft.util.NonNullList;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/**
 * Builds its index on the {@link IndexBuildQueue}'s thread, or on the calling thread once that queue stops.
 */
public class AsyncPrefixedSearchable extends PrefixedSearchable {

    private final IndexBuildQueue buildQueue;

    /**
     * Written by the build thread, read by the client thread once the queue finishes.
     */
    @Nullable
    private List<IIngredientListElement<?>> failed;

    public AsyncPrefixedSearchable(ISearchIndexBuilder<IIngredientListElement<?>> searchIndexBuilder, PrefixInfo prefixInfo, IndexBuildQueue buildQueue) {
        super(searchIndexBuilder, prefixInfo);
        this.buildQueue = buildQueue;
    }

    @Override
    public void submitAll(NonNullList<IIngredientListElement> ingredients) {
        if (!buildQueue.isRunning()) {
            super.submitAll(ingredients);
            return;
        }
        if (prefixInfo.getMode() == Config.SearchMode.DISABLED) {
            return;
        }
        buildQueue.submit(() -> {
            LoggedTimer timer = null;
            if (this.searchIndex == null) {
                timer = new LoggedTimer();
                timer.start("Asynchronously building [" + prefixInfo.getDesc() + "] search index");
            }
            for (IIngredientListElement<?> ingredient : ingredients) {
                if (Thread.currentThread().isInterrupted()) {
                    return;
                }
                try {
                    submit(ingredient);
                } catch (Throwable t) {
                    Log.get().error("Building {}'s search index failed on ingredient: {}", prefixInfo, ingredient.getDisplayName(), t);
                    if (this.failed == null) {
                        this.failed = new ArrayList<>();
                    }
                    this.failed.add(ingredient);
                }
            }
            build();
            if (timer != null) {
                timer.stop();
            }
        });
    }

    /**
     * Retries the ingredients that failed off-thread, since their strings may only be safe to get on the client thread.
     */
    @Override
    public void finish() {
        if (this.failed != null) {
            Log.get().info("{} search index had {} errors, retrying them on the client thread.", prefixInfo, this.failed.size());
            this.failed.forEach(this::submit);
            this.failed = null;
        }
        super.finish();
    }

}
