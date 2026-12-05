class Solution {
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);
        // more ones mean a smaller base: try the lengths from the largest possible (base 2) down to 3
        for (int ones = 60; ones >= 3; ones--) {
            long lo = 2;
            long hi = (long) Math.pow(num, 1.0 / (ones - 1)) + 1; // k^(ones-1) < n
            while (lo <= hi) {
                long mid = lo + (hi - lo) / 2;
                int cmp = compare(mid, ones, num);
                if (cmp == 0) {
                    return Long.toString(mid);
                }
                if (cmp < 0) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }
        return Long.toString(num - 1); // "11" in base n - 1 always works
    }

    /** Compares 1 + k + k^2 + ... + k^(ones-1) with num, stopping as soon as the sum exceeds num. */
    private int compare(long k, int ones, long num) {
        long sum = 0;
        long term = 1;
        for (int i = 0; i < ones; i++) {
            sum += term;
            if (sum > num) {
                return 1;
            }
            if (i + 1 < ones) {
                if (term > num / k) {
                    return 1; // the next term alone would exceed num (and could overflow)
                }
                term *= k;
            }
        }
        return sum == num ? 0 : -1;
    }
}
