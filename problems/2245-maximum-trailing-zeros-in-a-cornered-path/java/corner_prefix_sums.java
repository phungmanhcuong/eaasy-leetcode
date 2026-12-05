class Solution {
    public int maxTrailingZeros(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] row2 = new int[m][n + 1]; // prefix sums along each row
        int[][] row5 = new int[m][n + 1];
        int[][] col2 = new int[m + 1][n]; // prefix sums down each column
        int[][] col5 = new int[m + 1][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int twos = count(grid[r][c], 2);
                int fives = count(grid[r][c], 5);
                row2[r][c + 1] = row2[r][c] + twos;
                row5[r][c + 1] = row5[r][c] + fives;
                col2[r + 1][c] = col2[r][c] + twos;
                col5[r + 1][c] = col5[r][c] + fives;
            }
        }
        int best = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // vertical part including the corner, horizontal part excluding it
                int up2 = col2[r + 1][c];
                int up5 = col5[r + 1][c];
                int down2 = col2[m][c] - col2[r][c];
                int down5 = col5[m][c] - col5[r][c];
                int left2 = row2[r][c];
                int left5 = row5[r][c];
                int right2 = row2[r][n] - row2[r][c + 1];
                int right5 = row5[r][n] - row5[r][c + 1];
                best = Math.max(best, Math.min(up2 + left2, up5 + left5));
                best = Math.max(best, Math.min(up2 + right2, up5 + right5));
                best = Math.max(best, Math.min(down2 + left2, down5 + left5));
                best = Math.max(best, Math.min(down2 + right2, down5 + right5));
            }
        }
        return best;
    }

    private int count(int x, int p) {
        int k = 0;
        while (x % p == 0) {
            x /= p;
            k++;
        }
        return k;
    }
}
