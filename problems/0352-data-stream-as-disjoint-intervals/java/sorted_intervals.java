class SummaryRanges {
    private final TreeMap<Integer, Integer> intervals = new TreeMap<>(); // start -> end, disjoint and not adjacent

    public SummaryRanges() {
    }

    public void addNum(int value) {
        Map.Entry<Integer, Integer> before = intervals.floorEntry(value); // the interval starting at or before value
        if (before != null && before.getValue() >= value) {
            return; // already covered
        }
        boolean joinsLeft = before != null && before.getValue() == value - 1;
        Integer rightEnd = intervals.get(value + 1); // an interval that starts right after value
        if (joinsLeft && rightEnd != null) {
            intervals.put(before.getKey(), rightEnd); // value bridges two intervals
            intervals.remove(value + 1);
        } else if (joinsLeft) {
            intervals.put(before.getKey(), value);
        } else if (rightEnd != null) {
            intervals.remove(value + 1);
            intervals.put(value, rightEnd);
        } else {
            intervals.put(value, value);
        }
    }

    public int[][] getIntervals() {
        int[][] res = new int[intervals.size()][];
        int i = 0;
        for (Map.Entry<Integer, Integer> e : intervals.entrySet()) {
            res[i++] = new int[] {e.getKey(), e.getValue()};
        }
        return res;
    }
}
