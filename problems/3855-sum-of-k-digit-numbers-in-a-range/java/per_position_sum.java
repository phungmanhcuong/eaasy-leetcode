class Solution {
    private static final long MOD = 1_000_000_007L;

    public int sumOfNumbers(int l, int r, int k) {
        long m = r - l + 1; // allowed digits
        long digitSum = (long) (l + r) * m / 2;
        long repunit = (pow(10, k) - 1 + MOD) % MOD * pow(9, MOD - 2) % MOD; // 111...1 with k ones
        return (int) (digitSum % MOD * pow(m, k - 1) % MOD * repunit % MOD);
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
