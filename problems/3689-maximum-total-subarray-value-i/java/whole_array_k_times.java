class Solution {
    public long maxTotalValue(int[] nums, int k) {
        int hi = Integer.MIN_VALUE;
        int lo = Integer.MAX_VALUE;
        for (int x : nums) {
            hi = Math.max(hi, x);
            lo = Math.min(lo, x);
        }
        return (long) k * (hi - lo); // the whole array, k times
    }
}
