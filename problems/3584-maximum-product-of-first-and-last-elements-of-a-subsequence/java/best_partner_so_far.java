class Solution {
    public long maximumProduct(int[] nums, int m) {
        long best = Long.MIN_VALUE;
        long hi = Long.MIN_VALUE; // largest first number allowed so far
        long lo = Long.MAX_VALUE; // smallest first number allowed so far
        for (int j = m - 1; j < nums.length; j++) {
            int i = j - m + 1; // the newest index that is far enough back
            hi = Math.max(hi, nums[i]);
            lo = Math.min(lo, nums[i]);
            best = Math.max(best, Math.max(hi * nums[j], lo * nums[j])); // a sign flip may favour the smallest
        }
        return best;
    }
}
