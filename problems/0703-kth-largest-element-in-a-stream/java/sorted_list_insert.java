class KthLargest {
    private final List<Integer> sorted = new ArrayList<>(); // ascending
    private final int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int x : nums) {
            sorted.add(x);
        }
        Collections.sort(sorted);
    }

    public int add(int val) {
        int pos = Collections.binarySearch(sorted, val);
        if (pos < 0) {
            pos = -pos - 1; // insertion point
        }
        sorted.add(pos, val);
        return sorted.get(sorted.size() - k);
    }
}
