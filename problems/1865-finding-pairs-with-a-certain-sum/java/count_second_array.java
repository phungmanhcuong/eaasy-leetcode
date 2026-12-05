class FindSumPairs {
    private final int[] nums1;
    private final int[] nums2;
    private final Map<Integer, Integer> count = new HashMap<>(); // value -> how often it is in nums2

    public FindSumPairs(int[] nums1, int[] nums2) {
        this.nums1 = nums1;
        this.nums2 = nums2;
        for (int x : nums2) {
            count.merge(x, 1, Integer::sum);
        }
    }

    public void add(int index, int val) {
        count.merge(nums2[index], -1, Integer::sum); // the old value leaves
        nums2[index] += val;
        count.merge(nums2[index], 1, Integer::sum); // the new value arrives
    }

    public int count(int tot) {
        int pairs = 0;
        for (int x : nums1) { // nums1 is small (at most 1000)
            pairs += count.getOrDefault(tot - x, 0);
        }
        return pairs;
    }
}
