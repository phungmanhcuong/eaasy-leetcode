class Solution {
    public int maxAscendingSum(int[] nums) {
        int run = nums[0];
        int best = run;
        for (int i = 1; i < nums.length; i++) {
            run = nums[i] > nums[i - 1] ? run + nums[i] : nums[i]; // continue or start again
            best = Math.max(best, run);
        }
        return best;
    }
}
