package mezz.jei.search;

import mezz.jei.api.search.ISearchIndexBuilder;
import mezz.jei.config.Config;
import mezz.jei.gui.ingredients.IIngredientListElement;
import mezz.jei.startup.JeiStarter;
import mezz.jei.util.LoggedTimer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.NonNullList;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import javax.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/**
 * Gets its strings on the client thread a few milliseconds per tick, for strings from mod code that only expects
 * that thread, such as tooltips. The index is then baked in the background. Searches find nothing in it until it is
 * built, and {@link #finish()} builds the rest at once.
 */
public class TickedPrefixedSearchable extends PrefixedSearchable {

    private static final long MENU_BUDGET_NANOS = TimeUnit.MILLISECONDS.toNanos(20);
    private static final long WORLD_BUDGET_NANOS = TimeUnit.MILLISECONDS.toNanos(8);

    // Every ticked searchable shares one budget per tick. The first END handler of a tick starts it.
    private static boolean budgetStarted;
    private static long budgetDeadline;

    private final IndexBuildQueue buildQueue;
    private final Queue<IIngredientListElement<?>> pending = new ArrayDeque<>();
    private boolean ticking;
    // Read by whichever thread bakes the index
    @Nullable
    private volatile LoggedTimer timer;

    public TickedPrefixedSearchable(ISearchIndexBuilder<IIngredientListElement<?>> searchIndexBuilder, PrefixInfo prefixInfo, IndexBuildQueue buildQueue) {
        super(searchIndexBuilder, prefixInfo);
        this.buildQueue = buildQueue;
    }

    @Override
    public void submit(IIngredientListElement<?> ingredient) {
        if (pending.isEmpty()) {
            super.submit(ingredient);
        } else {
            pending.add(ingredient);
        }
    }

    @Override
    public void submitAll(NonNullList<IIngredientListElement> ingredients) {
        if (this.searchIndex != null) {
            super.submitAll(ingredients);
            return;
        }
        if (prefixInfo.getMode() == Config.SearchMode.DISABLED) {
            return;
        }
        if (!ticking) {
            LoggedTimer timer = new LoggedTimer();
            timer.start("Building [" + prefixInfo.getDesc() + "] search index over client ticks");
            this.timer = timer;
            this.ticking = true;
            MinecraftForge.EVENT_BUS.register(this);
        }
        for (IIngredientListElement<?> ingredient : ingredients) {
            pending.add(ingredient);
        }
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            budgetStarted = false;
            return;
        }
        // Tooltips run mod code that isn't thread-safe
        if (JeiStarter.isStarting()) {
            return;
        }
        if (!budgetStarted) {
            budgetStarted = true;
            budgetDeadline = System.nanoTime() + (Minecraft.getMinecraft().world == null ? MENU_BUDGET_NANOS : WORLD_BUDGET_NANOS);
        }
        while (!pending.isEmpty() && System.nanoTime() < budgetDeadline) {
            super.submit(pending.poll());
        }
        if (pending.isEmpty()) {
            stopTicking();
            buildQueue.submitOrRun(this::bake);
        }
    }

    /**
     * Must run on the client thread, after {@link IndexBuildQueue#finish()} so no background bake is left.
     */
    @Override
    public void finish() {
        while (!pending.isEmpty()) {
            super.submit(pending.poll());
        }
        stopTicking();
        bake();
    }

    @Override
    public void cancel() {
        pending.clear();
        stopTicking();
    }

    private void stopTicking() {
        if (ticking) {
            ticking = false;
            MinecraftForge.EVENT_BUS.unregister(this);
        }
    }

    private void bake() {
        build();
        LoggedTimer timer = this.timer;
        if (timer != null) {
            this.timer = null;
            timer.stop();
        }
    }

}
