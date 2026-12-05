class Solution {
    public int maxValueAfterReverse(int[] nums) {
        int n = nums.length;
        int base = 0;
        for (int i = 0; i + 1 < n; i++) {
            base += Math.abs(nums[i] - nums[i + 1]);
        }
        int best = 0;
        for (int l = 0; l < n; l++) {
            for (int r = l + 1; r < n; r++) {
                // reversing nums[l..r] only changes the pairs (l-1, l) and (r, r+1)
                int change = 0;
                if (l > 0) {
                    change += Math.abs(nums[l - 1] - nums[r]) - Math.abs(nums[l - 1] - nums[l]);
                }
                if (r + 1 < n) {
                    change += Math.abs(nums[l] - nums[r + 1]) - Math.abs(nums[r] - nums[r + 1]);
                }
                best = Math.max(best, change);
            }
        }
        return base + best;
    }
}
