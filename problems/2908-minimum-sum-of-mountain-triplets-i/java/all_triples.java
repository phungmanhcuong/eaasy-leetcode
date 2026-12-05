class Solution {
    public int minimumSum(int[] nums) {
        int n = nums.length;
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (nums[i] < nums[j] && nums[k] < nums[j]) { // a mountain: up, then down
                        best = Math.min(best, nums[i] + nums[j] + nums[k]);
                    }
                }
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
