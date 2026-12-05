class Solution {
    public int maximumANDSum(int[] nums, int numSlots) {
        int places = 2 * numSlots; // each slot holds two numbers
        int[] dp = new int[1 << places]; // dp[mask]: best sum with these places filled
        Arrays.fill(dp, -1);
        dp[0] = 0;
        int best = 0;
        for (int mask = 0; mask < (1 << places); mask++) {
            if (dp[mask] < 0) {
                continue;
            }
            int placed = Integer.bitCount(mask); // the next number to place
            if (placed == nums.length) {
                best = Math.max(best, dp[mask]);
                continue;
            }
            for (int p = 0; p < places; p++) {
                if ((mask >> p & 1) == 0) {
                    int slot = p / 2 + 1; // places 2k and 2k + 1 belong to slot k + 1
                    int next = mask | (1 << p);
                    dp[next] = Math.max(dp[next], dp[mask] + (nums[placed] & slot));
                }
            }
        }
        return best;
    }
}
