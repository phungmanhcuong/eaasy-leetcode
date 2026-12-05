class Solution {
    public int maxValue(int n, int index, int maxSum) {
        int lo = 1;
        int hi = maxSum;
        while (lo < hi) { // the largest peak whose cheapest array fits in maxSum
            int mid = lo + (hi - lo + 1) / 2;
            if (cost(mid, index) + cost(mid, n - 1 - index) - mid <= maxSum) { // the peak is counted twice
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    /** Smallest sum of the peak plus `len` numbers beside it, each 1 less than the last but at least 1. */
    private long cost(long peak, int len) {
        if (len >= peak - 1) { // falls all the way to 1, then stays at 1
            return peak * (peak + 1) / 2 + (len - (peak - 1));
        }
        long low = peak - len; // the last value beside the peak
        return (peak + low) * (len + 1) / 2;
    }
}
