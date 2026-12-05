class Solution {
    private static final long MOD = 1_000_000_007L;

    public int distanceSum(int m, int n, int k) {
        long rowPart = 0; // sum over pairs of rows of their distance
        for (long d = 1; d < m; d++) {
            rowPart = (rowPart + d * (m - d)) % MOD;
        }
        long colPart = 0;
        for (long d = 1; d < n; d++) {
            colPart = (colPart + d * (n - d)) % MOD;
        }
        long nn = (long) n * n % MOD;
        long mm = (long) m * m % MOD;
        long allPairs = (rowPart * nn + colPart * mm) % MOD; // every pair of cells, any columns / rows
        return (int) (allPairs * choose(m * n - 2, k - 2) % MOD);
    }

    private long choose(int a, int b) {
        long[] fact = new long[a + 1];
        fact[0] = 1;
        for (int i = 1; i <= a; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        return fact[a] * power(fact[b], MOD - 2) % MOD * power(fact[a - b], MOD - 2) % MOD;
    }

    private long power(long base, long exp) {
        long r = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                r = r * base % MOD;
            }
            base = base * base % MOD;
            exp >>= 1;
        }
        return r;
    }
}
