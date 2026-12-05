class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);
        long lo = 1;
        long hi = 2_000_000_000L; // the answer is guaranteed to be at most 2 * 10^9
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            // numbers in [1, mid] divisible by a, b or c
            long count = mid / a + mid / b + mid / c - mid / ab - mid / ac - mid / bc + mid / abc;
            if (count >= n) {
                hi = mid; // the n-th such number is at most mid
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }
}
