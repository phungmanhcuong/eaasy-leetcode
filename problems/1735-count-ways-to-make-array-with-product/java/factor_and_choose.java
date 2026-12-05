class Solution {
    private static final long MOD = 1_000_000_007;
    private static final int MAX = 10_000 + 20; // n + exponent stays below this
    private long[] fact;
    private long[] inv;

    public int[] waysToFillArray(int[][] queries) {
        fact = new long[MAX];
        inv = new long[MAX];
        fact[0] = 1;
        for (int i = 1; i < MAX; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        inv[MAX - 1] = power(fact[MAX - 1], MOD - 2);
        for (int i = MAX - 1; i > 0; i--) {
            inv[i - 1] = inv[i] * i % MOD;
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int n = queries[q][0];
            int k = queries[q][1];
            long ways = 1;
            for (int p = 2; (long) p * p <= k; p++) {
                int e = 0;
                while (k % p == 0) {
                    k /= p;
                    e++;
                }
                ways = ways * choose(e + n - 1, n - 1) % MOD; // spread e copies of p over n places
            }
            if (k > 1) {
                ways = ways * n % MOD; // one prime left with exponent 1: n places
            }
            res[q] = (int) ways;
        }
        return res;
    }

    private long choose(int a, int b) {
        return fact[a] * inv[b] % MOD * inv[a - b] % MOD;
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
