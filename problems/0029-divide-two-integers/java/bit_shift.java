class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE; // the only quotient that does not fit: 2^31
        }
        boolean negative = (dividend < 0) != (divisor < 0);
        // work with negative numbers: every int has a negative counterpart, but -MIN_VALUE does not exist
        int a = dividend > 0 ? -dividend : dividend;
        int b = divisor > 0 ? -divisor : divisor;
        int quotient = 0;
        for (int shift = 31; shift >= 0; shift--) {
            // is b * 2^shift still "within" a?  i.e. (b << shift) >= a, tested without overflowing:
            // b << shift does not overflow exactly when b >= MIN_VALUE >> shift
            if (b >= (Integer.MIN_VALUE >> shift) && (b << shift) >= a) {
                a -= b << shift;
                quotient -= 1 << shift; // collect the quotient as a negative number as well
            }
        }
        return negative ? quotient : -quotient;
    }
}
