class Solution {
    public int preimageSizeFZF(int k) {
        return (int) (countAtMost(k) - countAtMost(k - 1));
    }

    /** How many x >= 0 have at most k trailing zeros in x!. */
    private long countAtMost(long k) {
        if (k < 0) {
            return 0;
        }
        long lo = 0;
        long hi = 5 * k + 5;
        while (lo < hi) { // first x with more than k zeros
            long mid = (lo + hi) >>> 1;
            if (zeros(mid) > k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private long zeros(long x) {
        long count = 0;
        while (x > 0) {
            x /= 5;
            count += x;
        }
        return count;
    }
}
