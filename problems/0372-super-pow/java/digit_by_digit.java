class Solution {
    private static final int MOD = 1337;

    public int superPow(int a, int[] b) {
        int base = a % MOD;
        int res = 1;
        for (int digit : b) {
            // a^(10 * e + digit) = (a^e)^10 * a^digit
            res = power(res, 10) * power(base, digit) % MOD;
        }
        return res;
    }

    /** x^e mod 1337 by repeated squaring; x < 1337, so products stay far below the int limit. */
    private int power(int x, int e) {
        int res = 1;
        while (e > 0) {
            if ((e & 1) == 1) {
                res = res * x % MOD;
            }
            x = x * x % MOD;
            e >>= 1;
        }
        return res;
    }
}
