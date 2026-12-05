class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return nums[0]; // the two ranges below would both be empty
        }
        // the first and last house are neighbours: at most one of them is robbed
        return Math.max(robRow(nums, 0, n - 2), robRow(nums, 1, n - 1));
    }

    /** Problem 198 on the houses lo..hi standing in a row. */
    private int robRow(int[] nums, int lo, int hi) {
        int prev = 0;
        int cur = 0;
        for (int i = lo; i <= hi; i++) {
            int next = Math.max(cur, prev + nums[i]);
            prev = cur;
            cur = next;
        }
        return cur;
    }
}
