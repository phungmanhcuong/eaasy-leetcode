class Solution {
    public int minAbsoluteDifference(int[] nums) {
        int last1 = -1;
        int last2 = -1;
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                last1 = i;
                if (last2 >= 0) {
                    best = Math.min(best, i - last2); // the closest 2 before it
                }
            } else if (nums[i] == 2) {
                last2 = i;
                if (last1 >= 0) {
                    best = Math.min(best, i - last1); // the closest 1 before it
                }
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
