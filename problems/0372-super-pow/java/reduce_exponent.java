class Solution {
    public int superPow(int a, int[] b) {
        final int mod = 1337; // = 7 * 191, square-free
        final int phi = 1140; // (7 - 1) * (191 - 1)
        int e = 0;
        boolean zero = true;
        for (int digit : b) {
            e = (e * 10 + digit) % phi; // the exponent modulo phi, digit by digit
            zero &= digit == 0;
        }
        if (zero) {
            return 1; // a^0
        }
        // for a square-free modulus, a^k = a^(k mod phi + phi) for every k >= 1, coprime or not
        e += phi;
        long res = 1;
        long x = a % mod;
        while (e > 0) {
            if ((e & 1) == 1) {
                res = res * x % mod;
            }
            x = x * x % mod;
            e >>= 1;
        }
        return (int) res;
    }
}
