class Solution {
    public long maxStrength(int[] nums) {
        int n = nums.length;
        long best = Long.MIN_VALUE;
        for (int mask = 1; mask < (1 << n); mask++) { // every non-empty group
            long product = 1;
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 1) {
                    product *= nums[i];
                }
            }
            best = Math.max(best, product);
        }
        return best;
    }
}
