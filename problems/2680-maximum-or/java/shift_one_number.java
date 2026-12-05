class Solution {
    public long maximumOr(int[] nums, int k) {
        int n = nums.length;
        long[] suffix = new long[n + 1]; // OR of nums[i..]
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] | nums[i];
        }
        long best = 0;
        long prefix = 0; // OR of nums[..i-1]
        for (int i = 0; i < n; i++) {
            best = Math.max(best, prefix | ((long) nums[i] << k) | suffix[i + 1]); // double only nums[i]
            prefix |= nums[i];
        }
        return best;
    }
}
