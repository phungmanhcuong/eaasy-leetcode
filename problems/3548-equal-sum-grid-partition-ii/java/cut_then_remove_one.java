class Solution {
    public boolean canPartitionGrid(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] turned = new int[n][m]; // vertical cuts become horizontal cuts
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                turned[j][i] = grid[i][j];
            }
        }
        return horizontal(grid) || horizontal(turned);
    }

    private boolean horizontal(int[][] g) {
        int m = g.length;
        int n = g[0].length;
        long total = 0;
        Map<Long, Integer> below = new HashMap<>(); // values in the bottom part
        for (int[] row : g) {
            for (int v : row) {
                total += v;
                below.merge((long) v, 1, Integer::sum);
            }
        }
        Map<Long, Integer> above = new HashMap<>(); // values in the top part
        long top = 0;
        for (int i = 0; i + 1 < m; i++) { // cut below row i
            for (int v : g[i]) {
                top += v;
                above.merge((long) v, 1, Integer::sum);
                below.merge((long) v, -1, Integer::sum);
            }
            long bottom = total - top;
            if (top == bottom) {
                return true;
            }
            if (top > bottom && canLose(g, 0, i, top - bottom, above)) {
                return true;
            }
            if (bottom > top && canLose(g, i + 1, m - 1, bottom - top, below)) {
                return true;
            }
        }
        return false;
    }

    /** Can rows r1..r2 lose one cell worth d and stay in one piece? */
    private boolean canLose(int[][] g, int r1, int r2, long d, Map<Long, Integer> counts) {
        int rows = r2 - r1 + 1;
        int cols = g[0].length;
        if (rows * cols == 1) {
            return false; // the part would be empty
        }
        if (rows >= 2 && cols >= 2) {
            return counts.getOrDefault(d, 0) > 0; // any cell may go
        }
        if (rows == 1) { // a single row: only an end cell
            return g[r1][0] == d || g[r1][cols - 1] == d;
        }
        return g[r1][0] == d || g[r2][0] == d; // a single column: only the top or bottom cell
    }
}
