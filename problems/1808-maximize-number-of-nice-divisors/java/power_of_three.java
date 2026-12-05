class Solution {
    private static final long MOD = 1_000_000_007;

    public int maxNiceDivisors(int primeFactors) {
        int n = primeFactors;
        if (n <= 3) {
            return n; // too small to split usefully
        }
        if (n % 3 == 0) {
            return (int) power(3, n / 3);
        }
        if (n % 3 == 1) {
            return (int) (power(3, n / 3 - 1) * 4 % MOD); // 3 + 1 is worse than 2 + 2
        }
        return (int) (power(3, n / 3) * 2 % MOD);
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
