class Solution {
    public int maxSubArray(int[] nums) {
        return solve(nums, 0, nums.length - 1)[3];
    }

    /** For nums[lo..hi]: {total sum, best prefix sum, best suffix sum, best subarray sum}. */
    private int[] solve(int[] nums, int lo, int hi) {
        if (lo == hi) {
            return new int[] {nums[lo], nums[lo], nums[lo], nums[lo]};
        }
        int mid = (lo + hi) >>> 1;
        int[] a = solve(nums, lo, mid);
        int[] b = solve(nums, mid + 1, hi);
        return new int[] {
            a[0] + b[0],
            Math.max(a[1], a[0] + b[1]), // a prefix stays in the left half or covers it and continues
            Math.max(b[2], b[0] + a[2]), // the same for a suffix, mirrored
            Math.max(Math.max(a[3], b[3]), a[2] + b[1]) // left, right, or crossing the middle
        };
    }
}
