class Solution {
    public long[] countOfPairs(int n, int x, int y) {
        long[] diff = new long[n + 2]; // diff[d]: add to every distance from d on (prefix sums at the end)
        if (x > y) {
            int t = x;
            x = y;
            y = t;
        }
        if (y - x <= 1) { // the extra road does not help: a plain street
            addLine(diff, n);
        } else {
            int a = x - 1; // houses left of the cycle
            int b = n - y; // houses right of the cycle
            int len = y - x + 1; // houses on the cycle
            addLine(diff, a); // pairs inside the left tail
            addLine(diff, b); // pairs inside the right tail
            for (int d = 1; 2 * d <= len; d++) { // pairs inside the cycle
                addRange(diff, d, d, 2 * d == len ? len / 2 : len);
            }
            // from x, how many cycle houses are q steps away
            for (int q = 0; 2 * q <= len; q++) {
                long many = q == 0 || 2 * q == len ? 1 : 2;
                addRange(diff, q + 1, q + a, many); // left tail house p steps from x: distance p + q
                addRange(diff, q + 1, q + b, many); // right tail, measured from y
            }
            for (int p = 1; p <= a; p++) { // left tail to right tail: p + 1 + r
                addRange(diff, p + 2, p + 1 + b, 1);
            }
        }
        long[] res = new long[n];
        long run = 0;
        for (int d = 1; d <= n; d++) {
            run += diff[d];
            res[d - 1] = 2 * run; // ordered pairs
        }
        return res;
    }

    /** All pairs on a straight line of m houses: (m - d) pairs at distance d. */
    private void addLine(long[] diff, int m) {
        for (int d = 1; d < m; d++) {
            addRange(diff, d, d, m - d);
        }
    }

    private void addRange(long[] diff, int lo, int hi, long many) {
        if (lo > hi) {
            return;
        }
        diff[lo] += many;
        diff[Math.min(hi, diff.length - 2) + 1] -= many;
    }
}
