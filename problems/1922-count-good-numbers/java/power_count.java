class Solution {
    private static final long MOD = 1_000_000_007;

    public int countGoodNumbers(long n) {
        long even = (n + 1) / 2; // positions 0, 2, 4, ...: digits 0, 2, 4, 6, 8
        long odd = n / 2; // positions 1, 3, 5, ...: digits 2, 3, 5, 7
        return (int) (power(5, even) * power(4, odd) % MOD);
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
