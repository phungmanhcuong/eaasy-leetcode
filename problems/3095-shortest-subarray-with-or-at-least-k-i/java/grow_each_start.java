class Solution {
    public int minimumSubarrayLength(int[] nums, int k) {
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int or = 0;
            for (int j = i; j < nums.length; j++) {
                or |= nums[j];
                if (or >= k) {
                    best = Math.min(best, j - i + 1); // longer ones from this start are no better
                    break;
                }
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
