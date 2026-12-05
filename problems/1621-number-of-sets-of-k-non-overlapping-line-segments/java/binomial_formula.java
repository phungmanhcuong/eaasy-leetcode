class Solution {
    private static final long MOD = 1_000_000_007;

    public int numberOfSets(int n, int k) {
        int top = n + k - 1;
        long[] fact = new long[top + 1];
        fact[0] = 1;
        for (int i = 1; i <= top; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        // C(top, 2k) = top! / ((2k)! (top - 2k)!), dividing with modular inverses
        return (int) (fact[top] * inverse(fact[2 * k]) % MOD * inverse(fact[top - 2 * k]) % MOD);
    }

    private long inverse(long x) { // x^(p - 2) mod p (Fermat's little theorem)
        long result = 1;
        long base = x % MOD;
        for (long e = MOD - 2; e > 0; e >>= 1) {
            if ((e & 1) == 1) {
                result = result * base % MOD;
            }
            base = base * base % MOD;
        }
        return result;
    }
}
