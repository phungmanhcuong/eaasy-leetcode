class Solution {
    public int maxValidPairSum(int[] nums, int k) {
        long best = Long.MIN_VALUE;
        long leftMax = Long.MIN_VALUE; // largest nums[i] with i <= j - k
        for (int j = k; j < nums.length; j++) {
            leftMax = Math.max(leftMax, nums[j - k]);
            best = Math.max(best, leftMax + nums[j]);
        }
        return (int) best;
    }
}
