class Solution {
    public int largestMagicSquare(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] rowSum = new int[m][n + 1]; // rowSum[r][c]: sum of grid[r][0..c-1]
        int[][] colSum = new int[m + 1][n]; // colSum[r][c]: sum of grid[0..r-1][c]
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                rowSum[r][c + 1] = rowSum[r][c] + grid[r][c];
                colSum[r + 1][c] = colSum[r][c] + grid[r][c];
            }
        }
        for (int k = Math.min(m, n); k > 1; k--) { // the first size that works is the answer
            for (int r = 0; r + k <= m; r++) {
                for (int c = 0; c + k <= n; c++) {
                    if (magic(grid, rowSum, colSum, r, c, k)) {
                        return k;
                    }
                }
            }
        }
        return 1; // a single cell is always magic
    }

    private boolean magic(int[][] g, int[][] rowSum, int[][] colSum, int r, int c, int k) {
        int target = rowSum[r][c + k] - rowSum[r][c];
        for (int i = 0; i < k; i++) {
            if (rowSum[r + i][c + k] - rowSum[r + i][c] != target) {
                return false;
            }
            if (colSum[r + k][c + i] - colSum[r][c + i] != target) {
                return false;
            }
        }
        int d1 = 0;
        int d2 = 0;
        for (int i = 0; i < k; i++) {
            d1 += g[r + i][c + i];
            d2 += g[r + i][c + k - 1 - i];
        }
        return d1 == target && d2 == target;
    }
}
