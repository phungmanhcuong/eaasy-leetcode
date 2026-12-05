class MyHashMap {
    private final int[] values = new int[1_000_001];

    public MyHashMap() {
        Arrays.fill(values, -1); // -1 marks "absent": real values are never negative
    }

    public void put(int key, int value) {
        values[key] = value;
    }

    public int get(int key) {
        return values[key];
    }

    public void remove(int key) {
        values[key] = -1;
    }
}
