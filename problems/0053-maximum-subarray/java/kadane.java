class Solution {
    public int maxSubArray(int[] nums) {
        int best = nums[0];
        int cur = 0; // the best sum of a subarray that ends at the previous index
        for (int x : nums) {
            cur = Math.max(cur, 0) + x; // extend the previous run, unless it is negative: then start fresh
            best = Math.max(best, cur);
        }
        return best;
    }
}
