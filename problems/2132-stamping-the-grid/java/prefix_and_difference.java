class Solution {
    public boolean possibleToStamp(int[][] grid, int stampHeight, int stampWidth) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] filled = new int[m + 1][n + 1]; // prefix sums of occupied cells
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                filled[r + 1][c + 1] = filled[r][c + 1] + filled[r + 1][c] - filled[r][c] + grid[r][c];
            }
        }
        int[][] diff = new int[m + 1][n + 1]; // where stamps start and stop
        for (int r = 0; r + stampHeight <= m; r++) {
            for (int c = 0; c + stampWidth <= n; c++) {
                int r2 = r + stampHeight;
                int c2 = c + stampWidth;
                if (filled[r2][c2] - filled[r][c2] - filled[r2][c] + filled[r][c] == 0) { // all empty: stamp here
                    diff[r][c]++;
                    diff[r][c2]--;
                    diff[r2][c]--;
                    diff[r2][c2]++;
                }
            }
        }
        int[][] cover = new int[m + 1][n + 1]; // how many stamps cover each cell
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                cover[r + 1][c + 1] = cover[r][c + 1] + cover[r + 1][c] - cover[r][c] + diff[r][c];
                if (grid[r][c] == 0 && cover[r + 1][c + 1] == 0) {
                    return false; // an empty cell no stamp can reach
                }
            }
        }
        return true;
    }
}
