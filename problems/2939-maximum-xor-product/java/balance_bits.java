class Solution {
    public int maximumXorProduct(long a, long b, int n) {
        final long mod = 1_000_000_007;
        long mask = (1L << n) - 1;
        long x = a & ~mask; // bits from n upwards stay as they are
        long y = b & ~mask;
        for (int i = n - 1; i >= 0; i--) {
            long bit = 1L << i;
            if ((a & bit) == (b & bit)) {
                x |= bit; // both can be 1 at the same time
                y |= bit;
            } else if (x < y) {
                x |= bit; // exactly one gets the 1: give it to the smaller one
            } else {
                y |= bit;
            }
        }
        return (int) (x % mod * (y % mod) % mod);
    }
}
