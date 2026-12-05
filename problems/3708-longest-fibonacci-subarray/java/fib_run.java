class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }
        int best = 2;
        int run = 2; // length of the Fibonacci-like run ending here
        for (int i = 2; i < n; i++) {
            if ((long) nums[i - 1] + nums[i - 2] == nums[i]) {
                run++;
            } else {
                run = 2; // the last two numbers start a new run
            }
            best = Math.max(best, run);
        }
        return best;
    }
}
