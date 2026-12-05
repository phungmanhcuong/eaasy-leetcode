class Solution {
    private static final long MOD = 1_000_000_007L;
    private long[] fact;
    private long[] inv;

    public int countValidSequences(int n, int k) {
        fact = new long[n + 1];
        inv = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        inv[n] = pow(fact[n], MOD - 2);
        for (int i = n; i > 0; i--) {
            inv[i - 1] = inv[i] * i % MOD;
        }
        long all = choose(n - 1, k - 1); // every split of n into k positive parts
        long allOdd = (n - k) % 2 == 0 ? choose((n - k) / 2 + k - 1, k - 1) : 0; // every part odd
        return (int) ((all - allOdd + MOD) % MOD);
    }

    private long choose(int a, int b) {
        if (b < 0 || b > a) {
            return 0;
        }
        return fact[a] * inv[b] % MOD * inv[a - b] % MOD;
    }

    private long pow(long b, long e) {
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
