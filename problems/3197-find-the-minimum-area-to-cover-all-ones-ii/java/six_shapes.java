class Solution {
    private int[][] g;

    public int minimumSum(int[][] grid) {
        g = grid;
        int m = grid.length;
        int n = grid[0].length;
        int best = Integer.MAX_VALUE;
        for (int i = 0; i + 1 < m; i++) {
            for (int j = i + 1; j + 1 < m; j++) { // three strips across
                best = Math.min(best, box(0, i, 0, n - 1) + box(i + 1, j, 0, n - 1) + box(j + 1, m - 1, 0, n - 1));
            }
        }
        for (int i = 0; i + 1 < n; i++) {
            for (int j = i + 1; j + 1 < n; j++) { // three strips down
                best = Math.min(best, box(0, m - 1, 0, i) + box(0, m - 1, i + 1, j) + box(0, m - 1, j + 1, n - 1));
            }
        }
        for (int i = 0; i + 1 < m; i++) { // one cut across, then split the top or the bottom
            for (int c = 0; c + 1 < n; c++) {
                best = Math.min(best, box(0, i, 0, c) + box(0, i, c + 1, n - 1) + box(i + 1, m - 1, 0, n - 1));
                best = Math.min(best, box(0, i, 0, n - 1) + box(i + 1, m - 1, 0, c) + box(i + 1, m - 1, c + 1, n - 1));
            }
        }
        for (int c = 0; c + 1 < n; c++) { // one cut down, then split the left or the right
            for (int i = 0; i + 1 < m; i++) {
                best = Math.min(best, box(0, i, 0, c) + box(i + 1, m - 1, 0, c) + box(0, m - 1, c + 1, n - 1));
                best = Math.min(best, box(0, m - 1, 0, c) + box(0, i, c + 1, n - 1) + box(i + 1, m - 1, c + 1, n - 1));
            }
        }
        return best;
    }

    /** Area of the smallest rectangle covering the 1s in rows r1..r2, columns c1..c2 (0 if there are none). */
    private int box(int r1, int r2, int c1, int c2) {
        int top = Integer.MAX_VALUE;
        int bottom = -1;
        int left = Integer.MAX_VALUE;
        int right = -1;
        for (int i = r1; i <= r2; i++) {
            for (int j = c1; j <= c2; j++) {
                if (g[i][j] == 1) {
                    top = Math.min(top, i);
                    bottom = Math.max(bottom, i);
                    left = Math.min(left, j);
                    right = Math.max(right, j);
                }
            }
        }
        return bottom == -1 ? 0 : (bottom - top + 1) * (right - left + 1);
    }
}
