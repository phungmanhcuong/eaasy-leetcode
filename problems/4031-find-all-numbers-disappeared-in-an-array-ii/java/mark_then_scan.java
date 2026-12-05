class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] nums, int lower, int upper) {
        boolean[] seen = new boolean[upper + 2];
        for (int x : nums) {
            if (x <= upper) {
                seen[x] = true;
            }
        }
        List<List<Integer>> res = new ArrayList<>();
        int start = -1; // start of the current missing run
        for (int v = lower; v <= upper + 1; v++) {
            boolean missing = v <= upper && !seen[v];
            if (missing && start < 0) {
                start = v;
            } else if (!missing && start >= 0) {
                res.add(List.of(start, v - 1)); // the run just ended
                start = -1;
            }
        }
        return res;
    }
}
