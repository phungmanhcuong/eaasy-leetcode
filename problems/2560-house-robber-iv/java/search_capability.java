class Solution {
    public int minCapability(int[] nums, int k) {
        int lo = Integer.MAX_VALUE;
        int hi = 0;
        for (int x : nums) {
            lo = Math.min(lo, x);
            hi = Math.max(hi, x);
        }
        while (lo < hi) { // the smallest capability that still allows k robberies
            int mid = lo + (hi - lo) / 2;
            int robbed = 0;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] <= mid) {
                    robbed++;
                    i++; // skip the next house: no two neighbours
                }
            }
            if (robbed >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
