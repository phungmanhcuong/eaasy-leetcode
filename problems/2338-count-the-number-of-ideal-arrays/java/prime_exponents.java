class Solution {
    private static final long MOD = 1_000_000_007;

    public int idealArrays(int n, int maxValue) {
        int top = n + 20; // exponents are at most 13
        long[] fact = new long[top + 1];
        long[] inv = new long[top + 1];
        fact[0] = 1;
        for (int i = 1; i <= top; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        inv[top] = power(fact[top], MOD - 2);
        for (int i = top; i > 0; i--) {
            inv[i - 1] = inv[i] * i % MOD;
        }
        long total = 0;
        for (int v = 1; v <= maxValue; v++) {
            long ways = 1;
            int x = v;
            for (int p = 2; (long) p * p <= x; p++) {
                int e = 0;
                while (x % p == 0) {
                    x /= p;
                    e++;
                }
                if (e > 0) { // spread the e factors of p over the n positions
                    ways = ways * (fact[n - 1 + e] * inv[e] % MOD * inv[n - 1] % MOD) % MOD;
                }
            }
            if (x > 1) {
                ways = ways * n % MOD; // a prime that appears once: C(n, 1) = n
            }
            total = (total + ways) % MOD;
        }
        return (int) total;
    }

    private long power(long b, long e) {
        long r = 1;
        b %= MOD;
        for (; e > 0; e >>= 1, b = b * b % MOD) {
            if ((e & 1) == 1) {
                r = r * b % MOD;
            }
        }
        return r;
    }
}
