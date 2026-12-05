class Solution {
    private static final long MOD = 1_000_000_007;

    public int minNonZeroProduct(int p) {
        long top = (1L << p) - 1; // the largest number, which stays as it is
        long pairs = (1L << (p - 1)) - 1; // pairs that become (1, top - 1)
        return (int) (top % MOD * power((top - 1) % MOD, pairs) % MOD);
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
