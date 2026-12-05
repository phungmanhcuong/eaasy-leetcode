class MyHashSet {
    private static final int SIZE = 1009; // a prime number of buckets spreads the keys
    private final List<List<Integer>> buckets = new ArrayList<>();

    public MyHashSet() {
        for (int i = 0; i < SIZE; i++) {
            buckets.add(new LinkedList<>());
        }
    }

    private List<Integer> bucket(int key) {
        return buckets.get(key % SIZE);
    }

    public void add(int key) {
        List<Integer> b = bucket(key);
        if (!b.contains(key)) {
            b.add(key);
        }
    }

    public void remove(int key) {
        bucket(key).remove(Integer.valueOf(key)); // remove by value, not by position
    }

    public boolean contains(int key) {
        return bucket(key).contains(key);
    }
}
