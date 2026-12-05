class Solution {
    public int search(int[] nums, int target) {
        int lo = 0;
        int hi = nums.length; // the answer (first index with nums[i] >= target) lies in [lo, hi]
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid; // mid may be the first such index: keep it
            }
        }
        return lo < nums.length && nums[lo] == target ? lo : -1;
    }
}
