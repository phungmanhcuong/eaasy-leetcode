class Solution {
    public int findPeakElement(int[] nums) {
        int lo = 0;
        int hi = nums.length - 1; // a peak always exists inside [lo, hi]
        while (lo < hi) {
            int mid = (lo + hi) >>> 1; // mid < hi, so mid + 1 is a valid index
            if (nums[mid] < nums[mid + 1]) {
                lo = mid + 1; // going up to the right: a peak lies on that side
            } else {
                hi = mid; // going down to the right: mid is a peak or one lies to its left
            }
        }
        return lo;
    }
}
