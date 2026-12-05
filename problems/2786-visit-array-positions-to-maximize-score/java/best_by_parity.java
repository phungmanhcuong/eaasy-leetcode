class Solution {
    public long maxScore(int[] nums, int x) {
        long none = Long.MIN_VALUE / 4;
        long[] best = {none, none}; // best score of a path ending on an even / odd number
        best[nums[0] % 2] = nums[0]; // we must start at index 0
        for (int i = 1; i < nums.length; i++) {
            int p = nums[i] % 2;
            long here = Math.max(best[p], best[1 - p] - x) + nums[i]; // same parity is free, a switch costs x
            best[p] = Math.max(best[p], here);
        }
        return Math.max(best[0], best[1]);
    }
}
