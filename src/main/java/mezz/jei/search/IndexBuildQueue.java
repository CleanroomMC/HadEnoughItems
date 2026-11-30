package mezz.jei.search;

import mezz.jei.util.HEIThreadFactory;
import mezz.jei.util.Log;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Runs search index builds in submission order on one background thread, until {@link #finish()} or {@link #cancel()}.
 * Only the client thread calls these methods.
 */
public class IndexBuildQueue {

    @Nullable
    private final ExecutorService executor;

    public IndexBuildQueue(boolean background) {
        this.executor = background ? Executors.newSingleThreadExecutor(new HEIThreadFactory("HEI Search Tree Builder")) : null;
    }

    public boolean isRunning() {
        return executor != null && !executor.isShutdown();
    }

    public void submit(Runnable build) {
        if (executor == null) {
            throw new IllegalStateException("Background search index builds are disabled");
        }
        executor.execute(build);
    }

    /**
     * Runs the task after the queued builds, or right away when the queue is not running.
     */
    public void submitOrRun(Runnable task) {
        if (isRunning()) {
            submit(task);
        } else {
            task.run();
        }
    }

    /**
     * Completes on the build thread once the builds queued so far finish, or at once when the queue is not running.
     */
    public CompletableFuture<Void> whenIdle() {
        if (!isRunning()) {
            return CompletableFuture.completedFuture(null);
        }
        return CompletableFuture.runAsync(() -> {}, executor);
    }

    /**
     * Waits for the queued builds to finish, then stops the thread.
     */
    public void finish() {
        if (!isRunning()) {
            return;
        }
        executor.shutdown();
        try {
            if (!executor.awaitTermination(90, TimeUnit.SECONDS)) {
                Log.get().error("Search trees took over 90 seconds to build asynchronously, finishing them on the client thread");
                executor.shutdownNow();
                // A build checks for interrupts between ingredients, so wait for the current one before touching its builder
                if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                    Log.get().error("Search tree builder did not stop after being interrupted, its indexes may be incomplete");
                }
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Interrupts the running build and drops the queued ones.
     */
    public void cancel() {
        if (executor != null) {
            executor.shutdownNow();
        }
    }

}
