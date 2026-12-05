class Solution {
    public int numberOfGoodSubarraySplits(int[] nums) {
        final long mod = 1_000_000_007;
        long ways = 1;
        int prev = -1; // index of the previous 1
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                if (prev != -1) {
                    ways = ways * (i - prev) % mod; // the cut can go anywhere between the two 1s
                }
                prev = i;
            }
        }
        return prev == -1 ? 0 : (int) ways; // no 1 at all: no good split
    }
}
