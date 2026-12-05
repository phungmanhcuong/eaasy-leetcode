class Solution {
    public int maxProductPath(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        long[][] hi = new long[m][n]; // largest product of a path to this cell
        long[][] lo = new long[m][n]; // smallest product of a path to this cell
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                long v = grid[r][c];
                if (r == 0 && c == 0) {
                    hi[r][c] = v;
                    lo[r][c] = v;
                    continue;
                }
                long bestIn = Long.MIN_VALUE;
                long worstIn = Long.MAX_VALUE;
                if (r > 0) {
                    bestIn = Math.max(bestIn, hi[r - 1][c]);
                    worstIn = Math.min(worstIn, lo[r - 1][c]);
                }
                if (c > 0) {
                    bestIn = Math.max(bestIn, hi[r][c - 1]);
                    worstIn = Math.min(worstIn, lo[r][c - 1]);
                }
                // a negative value turns the smallest product into the largest one
                hi[r][c] = Math.max(bestIn * v, worstIn * v);
                lo[r][c] = Math.min(bestIn * v, worstIn * v);
            }
        }
        long best = hi[m - 1][n - 1];
        return best < 0 ? -1 : (int) (best % 1_000_000_007);
    }
}
