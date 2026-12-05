class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        long best = Long.MIN_VALUE;
        for (int end = k; end <= n; end++) {
            best = Math.max(best, prefix[end] - prefix[end - k]); // sum of nums[end - k .. end - 1]
        }
        return (double) best / k;
    }
}
