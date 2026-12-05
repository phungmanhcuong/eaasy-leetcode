class Solution {
    public int alternatingSubarray(int[] nums) {
        int best = -1;
        for (int i = 0; i + 1 < nums.length; i++) {
            int step = 1; // the next difference must be +1, then -1, then +1, ...
            int j = i;
            while (j + 1 < nums.length && nums[j + 1] - nums[j] == step) {
                j++;
                step = -step;
            }
            if (j > i) {
                best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }
}
