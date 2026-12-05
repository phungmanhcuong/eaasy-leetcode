class Solution {
    public int findKthNumber(int m, int n, int k) {
        int lo = 1;
        int hi = m * n; // at most 9 * 10^8: fits in an int
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countAtMost(mid, m, n) >= k) {
                hi = mid; // at least k entries are <= mid: the answer is mid or smaller
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Number of table entries i * j <= x. */
    private long countAtMost(int x, int m, int n) {
        long count = 0;
        for (int i = 1; i <= m; i++) {
            count += Math.min(x / i, n); // row i holds i, 2i, ..., ni
        }
        return count;
    }
}
