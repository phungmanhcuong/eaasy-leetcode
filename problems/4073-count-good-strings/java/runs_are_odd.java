class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countGoodStrings(long n) {
        return (int) (2 * fib(n)[0] % MOD); // first letter (2 ways) times splits into odd runs
    }

    /** {F(k), F(k + 1)} mod MOD by fast doubling, with F(0) = 0, F(1) = 1. */
    private long[] fib(long k) {
        if (k == 0) {
            return new long[] {0, 1};
        }
        long[] h = fib(k / 2);
        long a = h[0];
        long b = h[1];
        long c = a * ((2 * b - a + MOD) % MOD) % MOD; // F(2m)
        long d = (a * a + b * b) % MOD; // F(2m + 1)
        return k % 2 == 0 ? new long[] {c, d} : new long[] {d, (c + d) % MOD};
    }
}
