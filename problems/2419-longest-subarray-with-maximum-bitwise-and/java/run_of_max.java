class Solution {
    public int longestSubarray(int[] nums) {
        int top = 0;
        for (int x : nums) {
            top = Math.max(top, x);
        }
        int run = 0;
        int best = 0;
        for (int x : nums) {
            run = x == top ? run + 1 : 0; // any other number would lower the AND
            best = Math.max(best, run);
        }
        return best;
    }
}
