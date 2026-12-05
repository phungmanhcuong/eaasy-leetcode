class Solution {
    private static final long MOD = 1_000_000_007;

    public int numberOfSequence(int n, int[] sick) {
        long[] fact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        int healthy = n - sick.length;
        long ways = fact[healthy]; // any mix of all healthy children...
        int m = sick.length;
        int[] gaps = new int[m + 1];
        gaps[0] = sick[0]; // before the first sick child
        gaps[m] = n - 1 - sick[m - 1]; // after the last one
        for (int i = 1; i < m; i++) {
            gaps[i] = sick[i] - sick[i - 1] - 1; // between two sick children
        }
        for (int i = 0; i <= m; i++) {
            ways = ways * pow(fact[gaps[i]], MOD - 2) % MOD; // ...but each gap's own order is fixed below
            if (i > 0 && i < m && gaps[i] > 0) {
                ways = ways * pow(2, gaps[i] - 1) % MOD; // an inner gap grows from either end
            }
        }
        return (int) ways;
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
