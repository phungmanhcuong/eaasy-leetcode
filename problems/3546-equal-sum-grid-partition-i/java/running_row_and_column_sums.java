class Solution {
    public boolean canPartitionGrid(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        long[] rowSum = new long[m];
        long[] colSum = new long[n];
        long total = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                rowSum[i] += grid[i][j];
                colSum[j] += grid[i][j];
                total += grid[i][j];
            }
        }
        long run = 0;
        for (int i = 0; i + 1 < m; i++) { // cut below row i
            run += rowSum[i];
            if (run * 2 == total) {
                return true;
            }
        }
        run = 0;
        for (int j = 0; j + 1 < n; j++) { // cut right of column j
            run += colSum[j];
            if (run * 2 == total) {
                return true;
            }
        }
        return false;
    }
}
