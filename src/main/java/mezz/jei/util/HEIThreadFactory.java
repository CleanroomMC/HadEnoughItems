package mezz.jei.util;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class HEIThreadFactory implements ThreadFactory {

	private final String name;
	private final AtomicInteger count = new AtomicInteger();

	public HEIThreadFactory(String name) {
		this.name = name;
	}

	@Override
	public Thread newThread(Runnable task) {
		Thread thread = new Thread(task, name + " #" + count.incrementAndGet());
		thread.setDaemon(true);
		return thread;
	}

}
