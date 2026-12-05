class Solution {
    public int findMin(int[] nums) {
        int lo = 0;
        int hi = nums.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (nums[mid] > nums[hi]) {
                lo = mid + 1; // the drop is to the right of mid
            } else if (nums[mid] < nums[hi]) {
                hi = mid; // mid..hi is rising: the minimum is mid or to its left
            } else {
                hi--; // equal: cannot tell; nums[hi] has a copy at mid, so dropping it loses nothing
            }
        }
        return nums[lo];
    }
}
