class Solution {
    public int uniquePaths(int[][] grid) {
        final long mod = 1_000_000_007L;
        int m = grid.length;
        int n = grid[0].length;
        long[][] fromLeft = new long[m][n]; // paths arriving here moving right
        long[][] fromTop = new long[m][n]; // paths arriving here moving down
        fromLeft[0][0] = 1; // the start counts once
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                long r = fromLeft[i][j];
                long d = fromTop[i][j];
                long goRight;
                long goDown;
                if (grid[i][j] == 1 && !(i == 0 && j == 0)) { // a mirror turns you
                    goDown = r;
                    goRight = d;
                } else {
                    goRight = (r + d) % mod;
                    goDown = goRight;
                }
                if (j + 1 < n) {
                    fromLeft[i][j + 1] = (fromLeft[i][j + 1] + goRight) % mod;
                }
                if (i + 1 < m) {
                    fromTop[i + 1][j] = (fromTop[i + 1][j] + goDown) % mod;
                }
            }
        }
        return (int) ((fromLeft[m - 1][n - 1] + fromTop[m - 1][n - 1]) % mod);
    }
}
