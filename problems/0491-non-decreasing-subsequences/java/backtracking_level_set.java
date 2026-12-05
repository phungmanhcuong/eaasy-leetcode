class Solution {
    private final List<List<Integer>> res = new ArrayList<>();
    private final List<Integer> cur = new ArrayList<>();
    private int[] nums;

    public List<List<Integer>> findSubsequences(int[] nums) {
        this.nums = nums;
        extend(0);
        return res;
    }

    /** cur is a non-decreasing subsequence; choose its next element among the indices from `start` on. */
    private void extend(int start) {
        if (cur.size() >= 2) {
            res.add(new ArrayList<>(cur));
        }
        Set<Integer> usedHere = new HashSet<>(); // values already tried as the next element at this depth
        for (int i = start; i < nums.length; i++) {
            if (!cur.isEmpty() && nums[i] < cur.get(cur.size() - 1)) {
                continue; // would decrease
            }
            if (!usedHere.add(nums[i])) {
                continue; // an earlier index with the same value already produced these subsequences
            }
            cur.add(nums[i]);
            extend(i + 1);
            cur.remove(cur.size() - 1);
        }
    }
}
