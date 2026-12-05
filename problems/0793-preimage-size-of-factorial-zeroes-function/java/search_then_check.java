class Solution {
    public int preimageSizeFZF(int k) {
        long lo = 0;
        long hi = 5L * k + 5; // zeros(5k) >= k, so the answer cannot lie beyond
        while (lo < hi) {
            long mid = (lo + hi) >>> 1;
            if (zeros(mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return zeros(lo) == k ? 5 : 0; // if k is attained, it is attained by exactly five consecutive numbers
    }

    /** Number of trailing zeros of x!: the exponent of 5 in x!. */
    private long zeros(long x) {
        long count = 0;
        while (x > 0) {
            x /= 5;
            count += x;
        }
        return count;
    }
}
