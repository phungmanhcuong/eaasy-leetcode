class Solution {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
        int best = 0;
        int run = 0; // length of the good run ending here
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > threshold) {
                run = 0;
            } else if (run > 0 && nums[i] % 2 != nums[i - 1] % 2) {
                run++; // parity alternates: the run goes on
            } else {
                run = nums[i] % 2 == 0 ? 1 : 0; // a new run may start only at an even number
            }
            best = Math.max(best, run);
        }
        return best;
    }
}
