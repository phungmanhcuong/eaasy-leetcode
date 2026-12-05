class Solution {
    public long maximumScore(int[] nums) {
        int n = nums.length;
        long[] sufMin = new long[n]; // smallest number from i to the end
        sufMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            sufMin[i] = Math.min(sufMin[i + 1], nums[i]);
        }
        long best = Long.MIN_VALUE;
        long prefix = 0;
        for (int i = 0; i + 1 < n; i++) { // split after index i
            prefix += nums[i];
            best = Math.max(best, prefix - sufMin[i + 1]);
        }
        return best;
    }
}
