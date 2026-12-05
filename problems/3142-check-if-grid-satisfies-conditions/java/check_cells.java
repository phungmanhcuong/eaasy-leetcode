class Solution {
    public boolean satisfiesConditions(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i + 1 < m && grid[i][j] != grid[i + 1][j]) {
                    return false; // must equal the cell below
                }
                if (j + 1 < n && grid[i][j] == grid[i][j + 1]) {
                    return false; // must differ from the cell to the right
                }
            }
        }
        return true;
    }
}
