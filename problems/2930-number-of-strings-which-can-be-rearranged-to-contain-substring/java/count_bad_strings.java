class Solution {
    private static final long MOD = 1_000_000_007;

    public int stringCount(int n) {
        // A: no 'l'   B: fewer than two 'e'   C: no 't'
        long a = pow(25, n);
        long b = (pow(25, n) + n * pow(25, n - 1)) % MOD; // zero 'e' or exactly one 'e'
        long c = a;
        long ab = (pow(24, n) + n * pow(24, n - 1)) % MOD;
        long ac = pow(24, n);
        long bc = ab;
        long abc = (pow(23, n) + n * pow(23, n - 1)) % MOD;
        long bad = (a + b + c - ab - ac - bc + abc) % MOD;
        return (int) (((pow(26, n) - bad) % MOD + MOD) % MOD);
    }

    private long pow(long base, long exp) {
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
