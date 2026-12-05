class Solution {
    public int countPathsWithXorValue(int[][] grid, int k) {
        final int mod = 1_000_000_007;
        int m = grid.length;
        int n = grid[0].length;
        long[][][] ways = new long[m][n][16]; // ways[i][j][x]: paths to (i, j) with XOR x
        ways[0][0][grid[0][0]] = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                for (int x = 0; x < 16; x++) {
                    long from = 0;
                    if (i > 0) {
                        from += ways[i - 1][j][x]; // came from above
                    }
                    if (j > 0) {
                        from += ways[i][j - 1][x]; // came from the left
                    }
                    if (from > 0) {
                        int nx = x ^ grid[i][j];
                        ways[i][j][nx] = (ways[i][j][nx] + from) % mod;
                    }
                }
            }
        }
        return (int) ways[m - 1][n - 1][k];
    }
}
