class Solution {
    public int splitArray(int[] nums, int k) {
        int lo = 0; // no part can be smaller than the largest element
        int hi = 0; // one part holding everything always works
        for (int x : nums) {
            lo = Math.max(lo, x);
            hi += x;
        }
        while (lo < hi) { // smallest limit for which at most k parts suffice
            int mid = lo + (hi - lo) / 2;
            if (partsNeeded(nums, mid) <= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Fewest parts when no part may sum to more than limit (limit >= every element). */
    private int partsNeeded(int[] nums, int limit) {
        int parts = 1;
        int sum = 0;
        for (int x : nums) {
            if (sum + x > limit) {
                parts++; // x does not fit: it starts a new part
                sum = 0;
            }
            sum += x;
        }
        return parts;
    }
}
