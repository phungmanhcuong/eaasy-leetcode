class Solution {
    private static final long MOD = 1_000_000_007L;

    public int magicalSum(int m, int k, int[] nums) {
        int n = nums.length;
        long[] fact = new long[m + 1];
        long[] inv = new long[m + 1];
        fact[0] = 1;
        for (int i = 1; i <= m; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        inv[m] = power(fact[m], MOD - 2);
        for (int i = m; i > 0; i--) {
            inv[i - 1] = inv[i] * i % MOD;
        }
        // dp[used][carry][bits]: total weight so far
        long[][][] dp = new long[m + 1][m + 1][k + 1];
        dp[0][0][0] = 1;
        for (int i = 0; i < n; i++) {
            long[] pw = new long[m + 1]; // nums[i]^c / c!
            long p = 1;
            for (int c = 0; c <= m; c++) {
                pw[c] = p * inv[c] % MOD;
                p = p * nums[i] % MOD;
            }
            long[][][] next = new long[m + 1][m + 1][k + 1];
            for (int used = 0; used <= m; used++) {
                for (int carry = 0; carry <= m; carry++) {
                    for (int bits = 0; bits <= k; bits++) {
                        long cur = dp[used][carry][bits];
                        if (cur == 0) {
                            continue;
                        }
                        for (int c = 0; used + c <= m; c++) { // use index i c times
                            int total = carry + c;
                            int nb = bits + (total & 1); // this binary digit
                            if (nb > k) {
                                continue;
                            }
                            int nc = total >> 1; // the rest carries to the next digit
                            next[used + c][nc][nb] = (next[used + c][nc][nb] + cur * pw[c]) % MOD;
                        }
                    }
                }
            }
            dp = next;
        }
        long ans = 0;
        for (int carry = 0; carry <= m; carry++) {
            for (int bits = 0; bits <= k; bits++) {
                if (bits + Integer.bitCount(carry) == k) { // the leftover carry adds its own bits
                    ans = (ans + dp[m][carry][bits]) % MOD;
                }
            }
        }
        return (int) (ans * fact[m] % MOD); // every order of the sequence
    }

    private long power(long b, long e) {
        long r = 1;
        b %= MOD;
        while (e > 0) {
            if ((e & 1) == 1) {
                r = r * b % MOD;
            }
            b = b * b % MOD;
            e >>= 1;
        }
        return r;
    }
}
