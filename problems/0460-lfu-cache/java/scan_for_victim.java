class LFUCache {
    private final int capacity;
    private final Map<Integer, int[]> entries = new HashMap<>(); // key -> {value, frequency, time of last use}
    private int clock = 0;

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        int[] e = entries.get(key);
        if (e == null) {
            return -1;
        }
        e[1]++;
        e[2] = ++clock;
        return e[0];
    }

    public void put(int key, int val) {
        if (capacity == 0) {
            return;
        }
        int[] e = entries.get(key);
        if (e != null) {
            e[0] = val;
            e[1]++;
            e[2] = ++clock;
            return;
        }
        if (entries.size() == capacity) {
            Integer victim = null;
            for (Map.Entry<Integer, int[]> x : entries.entrySet()) { // smallest (frequency, last use)
                int[] v = x.getValue();
                int[] best = victim == null ? null : entries.get(victim);
                if (best == null || v[1] < best[1] || (v[1] == best[1] && v[2] < best[2])) {
                    victim = x.getKey();
                }
            }
            entries.remove(victim);
        }
        entries.put(key, new int[] {val, 1, ++clock});
    }
}
