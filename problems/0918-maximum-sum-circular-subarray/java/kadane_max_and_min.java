class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total = 0;
        int curMax = 0;
        int best = Integer.MIN_VALUE; // largest sum of an ordinary (non-wrapping) subarray
        int curMin = 0;
        int worst = Integer.MAX_VALUE; // smallest sum of an ordinary subarray
        for (int x : nums) {
            total += x;
            curMax = Math.max(curMax + x, x);
            best = Math.max(best, curMax);
            curMin = Math.min(curMin + x, x);
            worst = Math.min(worst, curMin);
        }
        if (best < 0) {
            return best; // all numbers are negative: "total - worst" would be the empty subarray
        }
        return Math.max(best, total - worst); // a wrapping subarray leaves out a middle piece: the smallest one
    }
}
