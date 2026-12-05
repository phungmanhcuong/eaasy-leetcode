class Solution {
    public int matrixScore(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int best = 0;
        for (int rows = 0; rows < (1 << m); rows++) { // bit r set: row r is flipped
            int score = 0;
            for (int c = 0; c < n; c++) {
                int ones = 0;
                for (int r = 0; r < m; r++) {
                    ones += grid[r][c] ^ (rows >> r & 1);
                }
                score += Math.max(ones, m - ones) << (n - 1 - c); // the best choice for this column
            }
            best = Math.max(best, score);
        }
        return best;
    }
}
