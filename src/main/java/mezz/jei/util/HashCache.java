package mezz.jei.util;

import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

public final class HashCache<K> extends Object2IntOpenHashMap<K> {

	/**
	 * Returns the cached hash, or {@link Long#MIN_VALUE} when there is none, so lookups never box.
	 */
	public synchronized long getHash(K key) {
		int hash = super.getInt(key);
		return hash != 0 || super.containsKey(key) ? hash : Long.MIN_VALUE;
	}

	@Override
	public synchronized int put(K key, int hash) {
		return super.put(key, hash);
	}

}
