class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countValidStrings(int n, int k) {
        long q = n / k; // every chain has q or q + 1 positions
        long longer = n % k; // chains with q + 1 positions
        long longChain = 26 * pow(25, q) % MOD; // 26 for its first letter, 25 for each next
        long shortChain = 26 * pow(25, q - 1) % MOD;
        return (int) (pow(longChain, longer) * pow(shortChain, k - longer) % MOD);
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
