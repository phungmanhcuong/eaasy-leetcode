class MyHashMap {
    private static final int SIZE = 1009;
    private final List<List<int[]>> buckets = new ArrayList<>(); // each entry is {key, value}

    public MyHashMap() {
        for (int i = 0; i < SIZE; i++) {
            buckets.add(new LinkedList<>());
        }
    }

    public void put(int key, int value) {
        for (int[] entry : buckets.get(key % SIZE)) {
            if (entry[0] == key) {
                entry[1] = value; // the key exists: overwrite
                return;
            }
        }
        buckets.get(key % SIZE).add(new int[] {key, value});
    }

    public int get(int key) {
        for (int[] entry : buckets.get(key % SIZE)) {
            if (entry[0] == key) {
                return entry[1];
            }
        }
        return -1;
    }

    public void remove(int key) {
        buckets.get(key % SIZE).removeIf(entry -> entry[0] == key);
    }
}
