class Solution {
    public int distinctSequences(int n) {
        final long mod = 1_000_000_007;
        if (n == 1) {
            return 6;
        }
        long[][] dp = new long[7][7]; // dp[a][b]: sequences whose last two rolls are a then b
        for (int a = 1; a <= 6; a++) {
            for (int b = 1; b <= 6; b++) {
                if (a != b && gcd(a, b) == 1) {
                    dp[a][b] = 1;
                }
            }
        }
        for (int len = 3; len <= n; len++) {
            long[][] next = new long[7][7];
            for (int a = 1; a <= 6; a++) {
                for (int b = 1; b <= 6; b++) {
                    if (dp[a][b] == 0) {
                        continue;
                    }
                    for (int c = 1; c <= 6; c++) {
                        if (c != b && c != a && gcd(b, c) == 1) { // neighbours coprime; equal rolls 3+ apart
                            next[b][c] = (next[b][c] + dp[a][b]) % mod;
                        }
                    }
                }
            }
            dp = next;
        }
        long total = 0;
        for (long[] row : dp) {
            for (long v : row) {
                total = (total + v) % mod;
            }
        }
        return (int) total;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
