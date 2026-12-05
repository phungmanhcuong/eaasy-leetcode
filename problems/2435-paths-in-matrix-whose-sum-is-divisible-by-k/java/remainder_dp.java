class Solution {
    public int numberOfPaths(int[][] grid, int k) {
        final long mod = 1_000_000_007;
        int m = grid.length;
        int n = grid[0].length;
        long[][] ways = new long[n][k]; // ways[c][r]: paths to (row, c) with sum % k == r (current row)
        for (int row = 0; row < m; row++) {
            for (int c = 0; c < n; c++) {
                long[] here = new long[k];
                int v = grid[row][c] % k;
                if (row == 0 && c == 0) {
                    here[v] = 1;
                } else {
                    for (int r = 0; r < k; r++) {
                        long from = (row > 0 ? ways[c][r] : 0) + (c > 0 ? ways[c - 1][r] : 0); // above + left
                        here[(r + v) % k] = (here[(r + v) % k] + from) % mod;
                    }
                }
                ways[c] = here;
            }
        }
        return (int) ways[n - 1][0];
    }
}
