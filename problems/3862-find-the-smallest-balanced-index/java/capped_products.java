class Solution {
    public int smallestBalancedIndex(int[] nums) {
        int n = nums.length;
        final long cap = 200_000_000_000_000L; // above any possible sum (1e5 * 1e9)
        long[] right = new long[n + 1]; // product of nums[i ..], capped
        right[n] = 1;
        for (int i = n - 1; i >= 0; i--) {
            right[i] = right[i + 1] > cap / nums[i] ? cap : Math.min(cap, right[i + 1] * nums[i]);
        }
        long left = 0; // sum of nums[.. i - 1]
        for (int i = 0; i < n; i++) {
            if (left == right[i + 1]) {
                return i;
            }
            left += nums[i];
        }
        return -1;
    }
}
