class Solution {
    public int racecar(int target) {
        int[] dp = new int[target + 1]; // dp[t]: shortest sequence that ends at position t with speed +1
        for (int t = 1; t <= target; t++) {
            int k = 32 - Integer.numberOfLeadingZeros(t); // number of bits: 2^(k-1) <= t < 2^k
            if (t == (1 << k) - 1) {
                dp[t] = k; // k accelerations land exactly on t
                continue;
            }
            // overshoot: k accelerations to 2^k - 1, reverse, then cover the distance back
            dp[t] = k + 1 + dp[(1 << k) - 1 - t];
            // undershoot: k - 1 accelerations, reverse, j accelerations backwards, reverse, then the rest
            for (int j = 0; j < k - 1; j++) {
                int reached = (1 << (k - 1)) - 1 - ((1 << j) - 1);
                dp[t] = Math.min(dp[t], (k - 1) + 1 + j + 1 + dp[t - reached]);
            }
        }
        return dp[target];
    }
}
