class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        boolean negative = (dividend < 0) != (divisor < 0);
        int a = dividend > 0 ? -dividend : dividend; // both negative, see bit_shift
        int b = divisor > 0 ? -divisor : divisor;
        int quotient = 0;
        while (a <= b) { // |a| >= |b|: the divisor still fits
            int chunk = b; // b * count, doubled while it still fits
            int count = -1;
            // chunk >= MIN/2 keeps chunk + chunk inside the int range
            while (chunk >= Integer.MIN_VALUE / 2 && chunk + chunk >= a) {
                chunk += chunk;
                count += count;
            }
            a -= chunk;
            quotient += count;
        }
        return negative ? quotient : -quotient;
    }
}
