class SummaryRanges {
    private final TreeSet<Integer> values = new TreeSet<>(); // distinct values, sorted

    public SummaryRanges() {
    }

    public void addNum(int value) {
        values.add(value);
    }

    public int[][] getIntervals() {
        List<int[]> res = new ArrayList<>();
        for (int v : values) {
            if (!res.isEmpty() && res.get(res.size() - 1)[1] == v - 1) {
                res.get(res.size() - 1)[1] = v; // v continues the current run
            } else {
                res.add(new int[] {v, v});
            }
        }
        return res.toArray(new int[0][]);
    }
}
