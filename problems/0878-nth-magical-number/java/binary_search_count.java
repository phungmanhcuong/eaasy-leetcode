class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        final long mod = 1_000_000_007;
        long lcm = (long) a / gcd(a, b) * b;
        long lo = 1;
        long hi = (long) n * Math.min(a, b); // the n-th multiple of the smaller number is certainly enough
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            // magical numbers <= mid: multiples of a, plus multiples of b, minus those counted twice
            if (mid / a + mid / b - mid / lcm >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) (lo % mod);
    }

    private int gcd(int x, int y) {
        return y == 0 ? x : gcd(y, x % y);
    }
}
