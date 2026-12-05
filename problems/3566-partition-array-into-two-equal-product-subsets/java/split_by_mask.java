class Solution {
    public boolean checkEqualPartitions(int[] nums, long target) {
        int n = nums.length;
        for (int mask = 1; mask < (1 << n) - 1; mask++) { // both groups non-empty
            if (product(nums, mask, target) == target && product(nums, ~mask & ((1 << n) - 1), target) == target) {
                return true;
            }
        }
        return false;
    }

    /** Product of the chosen numbers, or -1 once it passes the target. */
    private long product(int[] nums, int mask, long target) {
        long p = 1;
        for (int i = 0; i < nums.length; i++) {
            if ((mask >> i & 1) == 1) {
                if (p > target / nums[i]) {
                    return -1; // too big already
                }
                p *= nums[i];
            }
        }
        return p;
    }
}
