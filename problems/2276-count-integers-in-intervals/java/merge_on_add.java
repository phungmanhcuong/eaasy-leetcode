class CountIntervals {
    private final TreeMap<Integer, Integer> parts = new TreeMap<>(); // start -> end, never overlapping
    private int total = 0;

    public CountIntervals() {
    }

    public void add(int left, int right) {
        Map.Entry<Integer, Integer> e;
        // swallow every stored interval that overlaps [left, right]
        while ((e = parts.floorEntry(right)) != null && e.getValue() >= left) {
            left = Math.min(left, e.getKey());
            right = Math.max(right, e.getValue());
            total -= e.getValue() - e.getKey() + 1;
            parts.remove(e.getKey());
        }
        parts.put(left, right);
        total += right - left + 1;
    }

    public int count() {
        return total;
    }
}
