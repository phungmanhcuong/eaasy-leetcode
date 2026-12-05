class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int[][] flipped = new int[m][];
        for (int r = 0; r < m; r++) {
            flipped[r] = grid[m - 1 - r]; // upside-down pyramids are pyramids of the flipped grid
        }
        return count(grid) + count(flipped);
    }

    /** Pyramids with the top cell above the base. */
    private int count(int[][] g) {
        int m = g.length;
        int n = g[0].length;
        int[][] h = new int[m][n]; // h[r][c]: tallest pyramid with its top at (r, c)
        int total = 0;
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (g[r][c] == 0) {
                    continue;
                }
                if (r == m - 1 || c == 0 || c == n - 1) {
                    h[r][c] = 1; // only a single cell fits here
                } else {
                    h[r][c] = 1 + Math.min(h[r + 1][c], Math.min(h[r + 1][c - 1], h[r + 1][c + 1]));
                }
                total += h[r][c] - 1; // heights 2..h all count
            }
        }
        return total;
    }
}
