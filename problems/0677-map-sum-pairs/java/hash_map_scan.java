class MapSum {
    private final Map<String, Integer> values = new HashMap<>();

    public MapSum() {
    }

    public void insert(String key, int val) {
        values.put(key, val);
    }

    public int sum(String prefix) {
        int total = 0;
        for (Map.Entry<String, Integer> e : values.entrySet()) {
            if (e.getKey().startsWith(prefix)) {
                total += e.getValue();
            }
        }
        return total;
    }
}
