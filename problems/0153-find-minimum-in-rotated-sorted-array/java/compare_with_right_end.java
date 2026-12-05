class Solution {
    public int findMin(int[] nums) {
        int lo = 0;
        int hi = nums.length - 1; // the minimum is always inside [lo, hi]
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (nums[mid] > nums[hi]) {
                lo = mid + 1; // mid is in the upper run: the minimum is to its right
            } else {
                hi = mid; // mid is in the lower run: the minimum is mid or to its left
            }
        }
        return nums[lo];
    }
}
