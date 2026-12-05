class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int best = 0;
        int run = 0; // length of the run of ones that ends at the current position
        for (int x : nums) {
            run = x == 1 ? run + 1 : 0;
            best = Math.max(best, run);
        }
        return best;
    }
}
