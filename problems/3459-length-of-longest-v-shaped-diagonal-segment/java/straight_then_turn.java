class Solution {
    private static final int[][] DIRS = {{1, 1}, {1, -1}, {-1, -1}, {-1, 1}}; // clockwise order

    public int lenOfVDiagonal(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][][] straight = new int[4][m][n]; // cells of the pattern starting here, no turn
        int[][][] turn = new int[4][m][n]; // ... with one clockwise turn still allowed
        for (int d = 0; d < 4; d++) {
            fill(grid, straight[d], null, d, null);
        }
        for (int d = 0; d < 4; d++) {
            fill(grid, turn[d], straight[(d + 1) % 4], d, (d + 1) % 4);
        }
        int best = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    for (int d = 0; d < 4; d++) {
                        best = Math.max(best, turn[d][i][j]);
                    }
                }
            }
        }
        return best;
    }

    /** Fill table t for direction d; with turnTable set, a turn into direction nd is also allowed. */
    private void fill(int[][] grid, int[][] t, int[][] turnTable, int d, Integer nd) {
        int m = grid.length;
        int n = grid[0].length;
        int di = DIRS[d][0];
        int dj = DIRS[d][1];
        for (int step = 0; step < m; step++) {
            int i = di == 1 ? m - 1 - step : step; // the next row is always done first
            for (int j = 0; j < n; j++) {
                int want = grid[i][j] == 2 ? 0 : 2; // the value the next cell must have
                int best = 1;
                int a = i + di;
                int b = j + dj;
                if (a >= 0 && a < m && b >= 0 && b < n && grid[a][b] == want) {
                    best = 1 + t[a][b]; // keep going straight
                }
                if (turnTable != null) {
                    int a2 = i + DIRS[nd][0];
                    int b2 = j + DIRS[nd][1];
                    if (a2 >= 0 && a2 < m && b2 >= 0 && b2 < n && grid[a2][b2] == want) {
                        best = Math.max(best, 1 + turnTable[a2][b2]); // turn here, then straight
                    }
                }
                t[i][j] = best;
            }
        }
    }
}
