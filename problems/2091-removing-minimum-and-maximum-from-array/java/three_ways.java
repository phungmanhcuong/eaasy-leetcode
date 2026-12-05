class Solution {
    public int minimumDeletions(int[] nums) {
        int n = nums.length;
        int lo = 0;
        int hi = 0;
        for (int k = 1; k < n; k++) {
            if (nums[k] < nums[lo]) {
                lo = k;
            }
            if (nums[k] > nums[hi]) {
                hi = k;
            }
        }
        int i = Math.min(lo, hi);
        int j = Math.max(lo, hi);
        // both from the front, both from the back, or the left one from the front and the right one from the back
        return Math.min(j + 1, Math.min(n - i, i + 1 + n - j));
    }
}
