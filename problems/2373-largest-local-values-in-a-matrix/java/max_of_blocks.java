class Solution {
    public int[][] largestLocal(int[][] grid) {
        int n = grid.length;
        int[][] res = new int[n - 2][n - 2];
        for (int r = 0; r < n - 2; r++) {
            for (int c = 0; c < n - 2; c++) {
                int best = 0;
                for (int i = r; i < r + 3; i++) {
                    for (int j = c; j < c + 3; j++) {
                        best = Math.max(best, grid[i][j]);
                    }
                }
                res[r][c] = best; // the largest value in the block starting at (r, c)
            }
        }
        return res;
    }
}
