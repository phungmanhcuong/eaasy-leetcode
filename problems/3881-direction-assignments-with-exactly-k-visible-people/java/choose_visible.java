class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countVisiblePeople(int n, int pos, int k) {
        long num = 1; // (n - 1)! / (n - 1 - k)!
        long den = 1; // k!
        for (int i = 0; i < k; i++) {
            num = num * (n - 1 - i) % MOD;
            den = den * (i + 1) % MOD;
        }
        long choose = num * pow(den, MOD - 2) % MOD; // which k of the others are visible
        return (int) (choose * 2 % MOD); // the person at pos faces either way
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
