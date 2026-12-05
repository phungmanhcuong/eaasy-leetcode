class Solution {
    private int[][] g;
    private int m;
    private int n;

    public boolean isPossibleToCutPath(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        g = new int[m][];
        for (int r = 0; r < m; r++) {
            g[r] = grid[r].clone();
        }
        return !path(0, 0) || !path(0, 0); // no second path that avoids the first one's cells
    }

    /** Looks for a path to the end, moving down or right, erasing every cell it tries. */
    private boolean path(int r, int c) {
        if (r == m - 1 && c == n - 1) {
            return true;
        }
        g[r][c] = 0; // never use this cell again
        if (r + 1 < m && g[r + 1][c] == 1 && path(r + 1, c)) {
            return true;
        }
        return c + 1 < n && g[r][c + 1] == 1 && path(r, c + 1);
    }
}
