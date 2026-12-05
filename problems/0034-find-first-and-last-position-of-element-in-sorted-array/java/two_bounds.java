class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        if (first == nums.length || nums[first] != target) {
            return new int[] {-1, -1};
        }
        // the last target sits just before the first value greater than target
        int last = lowerBound(nums, (long) target + 1) - 1;
        return new int[] {first, last};
    }

    /** The first index whose value is >= x; nums.length when there is none. */
    private int lowerBound(int[] nums, long x) {
        int lo = 0;
        int hi = nums.length; // the answer lies in [lo, hi]
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (nums[mid] < x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
