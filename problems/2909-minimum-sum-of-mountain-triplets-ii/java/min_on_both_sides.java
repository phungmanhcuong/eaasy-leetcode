class Solution {
    public int minimumSum(int[] nums) {
        int n = nums.length;
        int[] rightMin = new int[n]; // smallest number after index j
        rightMin[n - 1] = Integer.MAX_VALUE;
        for (int j = n - 2; j >= 0; j--) {
            rightMin[j] = Math.min(rightMin[j + 1], nums[j + 1]);
        }
        int leftMin = Integer.MAX_VALUE; // smallest number before index j
        long best = Long.MAX_VALUE;
        for (int j = 0; j < n; j++) {
            if (leftMin < nums[j] && rightMin[j] < nums[j]) { // nums[j] can be the peak
                best = Math.min(best, (long) leftMin + nums[j] + rightMin[j]);
            }
            leftMin = Math.min(leftMin, nums[j]);
        }
        return best == Long.MAX_VALUE ? -1 : (int) best;
    }
}
