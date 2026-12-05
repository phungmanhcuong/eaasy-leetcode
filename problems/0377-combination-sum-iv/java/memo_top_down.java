class Solution {
    private int[] nums;
    private Integer[] memo;

    public int combinationSum4(int[] nums, int target) {
        this.nums = nums;
        memo = new Integer[target + 1];
        return ways(target);
    }

    private int ways(int t) {
        if (t == 0) {
            return 1; // the empty sequence
        }
        if (memo[t] != null) {
            return memo[t];
        }
        int total = 0;
        for (int x : nums) {
            if (x <= t) {
                total += ways(t - x); // choose x as the first number
            }
        }
        memo[t] = total;
        return total;
    }
}
