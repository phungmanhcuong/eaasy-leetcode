class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        long[] sufMin = new long[n]; // smallest from i to the end
        sufMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            sufMin[i] = Math.min(sufMin[i + 1], nums[i]);
        }
        long preMax = Long.MIN_VALUE; // largest from 0 to i
        for (int i = 0; i < n; i++) {
            preMax = Math.max(preMax, nums[i]);
            if (preMax - sufMin[i] <= k) {
                return i;
            }
        }
        return -1;
    }
}
