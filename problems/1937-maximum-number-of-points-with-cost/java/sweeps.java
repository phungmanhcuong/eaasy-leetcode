class Solution {
    public long maxPoints(int[][] points) {
        int n = points[0].length;
        long[] prev = new long[n];
        for (int c = 0; c < n; c++) {
            prev[c] = points[0][c];
        }
        for (int r = 1; r < points.length; r++) {
            long[] left = new long[n]; // best prev[j] - (c - j) for j <= c
            long[] right = new long[n]; // best prev[j] - (j - c) for j >= c
            left[0] = prev[0];
            for (int c = 1; c < n; c++) {
                left[c] = Math.max(prev[c], left[c - 1] - 1); // moving one column further costs 1 more
            }
            right[n - 1] = prev[n - 1];
            for (int c = n - 2; c >= 0; c--) {
                right[c] = Math.max(prev[c], right[c + 1] - 1);
            }
            long[] cur = new long[n];
            for (int c = 0; c < n; c++) {
                cur[c] = points[r][c] + Math.max(left[c], right[c]);
            }
            prev = cur;
        }
        long best = Long.MIN_VALUE;
        for (long v : prev) {
            best = Math.max(best, v);
        }
        return best;
    }
}
