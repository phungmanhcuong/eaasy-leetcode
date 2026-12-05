class Solution {
    private int[] nums;
    private Integer[] memo;

    public int rob(int[] nums) {
        this.nums = nums;
        memo = new Integer[nums.length];
        return best(0);
    }

    /** Best loot from the houses i, i + 1, ... */
    private int best(int i) {
        if (i >= nums.length) {
            return 0;
        }
        if (memo[i] == null) {
            memo[i] = Math.max(best(i + 1), nums[i] + best(i + 2)); // skip house i, or rob it and skip i + 1
        }
        return memo[i];
    }
}
