class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countGoodArrays(int n, int m, int k) {
        long[] fact = new long[n];
        fact[0] = 1;
        for (int i = 1; i < n; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        long choose = fact[n - 1] * power(fact[k], MOD - 2) % MOD * power(fact[n - 1 - k], MOD - 2) % MOD;
        long ways = choose * m % MOD * power(m - 1, n - 1 - k) % MOD; // first value, then each change
        return (int) ways;
    }

    private long power(long base, long exp) {
        long result = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = result * base % MOD;
            }
            base = base * base % MOD;
            exp >>= 1;
        }
        return result;
    }
}
