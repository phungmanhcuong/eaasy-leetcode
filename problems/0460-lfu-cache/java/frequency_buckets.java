class LFUCache {
    private final int capacity;
    private final Map<Integer, Integer> value = new HashMap<>();
    private final Map<Integer, Integer> freq = new HashMap<>(); // key -> number of uses
    // frequency -> keys with that frequency, least recently used first
    private final Map<Integer, LinkedHashSet<Integer>> keysAt = new HashMap<>();
    private int minFreq = 0; // smallest frequency present in the cache

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!value.containsKey(key)) {
            return -1;
        }
        touch(key);
        return value.get(key);
    }

    public void put(int key, int val) {
        if (capacity == 0) {
            return;
        }
        if (value.containsKey(key)) {
            value.put(key, val);
            touch(key);
            return;
        }
        if (value.size() == capacity) {
            LinkedHashSet<Integer> candidates = keysAt.get(minFreq);
            int victim = candidates.iterator().next(); // least frequent; among those the least recently used
            candidates.remove(victim);
            value.remove(victim);
            freq.remove(victim);
        }
        value.put(key, val);
        freq.put(key, 1);
        keysAt.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
        minFreq = 1; // a new key always has the smallest frequency
    }

    /** Moves the key from its frequency bucket to the next one. */
    private void touch(int key) {
        int f = freq.get(key);
        freq.put(key, f + 1);
        LinkedHashSet<Integer> bucket = keysAt.get(f);
        bucket.remove(key);
        if (bucket.isEmpty()) {
            keysAt.remove(f); // drop empty buckets, so memory stays O(capacity)
            if (f == minFreq) {
                minFreq = f + 1; // the key itself now sits at f + 1
            }
        }
        keysAt.computeIfAbsent(f + 1, k -> new LinkedHashSet<>()).add(key); // most recent at the end
    }
}
