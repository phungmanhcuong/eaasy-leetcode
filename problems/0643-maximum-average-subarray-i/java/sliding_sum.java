class Solution {
    public double findMaxAverage(int[] nums, int k) {
        long sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i]; // the first window
        }
        long best = sum;
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k]; // one element enters, one leaves
            best = Math.max(best, sum);
        }
        return (double) best / k; // the window size is fixed: the largest sum gives the largest average
    }
}
