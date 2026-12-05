class Solution {
    public double myPow(double x, int n) {
        long e = n; // long: -n overflows int when n is the smallest int
        if (e < 0) {
            x = 1 / x;
            e = -e;
        }
        double res = 1;
        while (e > 0) {
            if ((e & 1) == 1) {
                res *= x; // this bit of the exponent is set: this power of x belongs in the result
            }
            x *= x; // x, x^2, x^4, x^8, ...
            e >>= 1;
        }
        return res;
    }
}
