class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        final int none = Integer.MIN_VALUE;
        // dp[r1][r2]: most cherries when both walkers have made t steps and stand in rows r1 and r2
        int[][] dp = new int[n][n];
        for (int[] row : dp) {
            Arrays.fill(row, none);
        }
        dp[0][0] = grid[0][0];
        for (int t = 1; t <= 2 * (n - 1); t++) {
            int[][] next = new int[n][n];
            for (int[] row : next) {
                Arrays.fill(row, none);
            }
            for (int r1 = Math.max(0, t - (n - 1)); r1 <= Math.min(n - 1, t); r1++) {
                int c1 = t - r1; // after t steps: row + column = t
                if (grid[r1][c1] < 0) {
                    continue;
                }
                for (int r2 = r1; r2 <= Math.min(n - 1, t); r2++) { // by symmetry keep r1 <= r2
                    int c2 = t - r2;
                    if (grid[r2][c2] < 0) {
                        continue;
                    }
                    int best = none; // each walker came from above (row - 1) or from the left (same row)
                    for (int p1 = r1 - 1; p1 <= r1; p1++) {
                        for (int p2 = r2 - 1; p2 <= r2; p2++) {
                            if (p1 >= 0 && p2 >= 0 && p1 <= p2 && p2 < n && p1 < n && dp[p1][p2] != none) {
                                best = Math.max(best, dp[p1][p2]);
                            }
                        }
                    }
                    if (best == none) {
                        continue;
                    }
                    best += grid[r1][c1];
                    if (r1 != r2) {
                        best += grid[r2][c2]; // the same cell is picked only once
                    }
                    next[r1][r2] = best;
                }
            }
            dp = next;
        }
        return Math.max(0, dp[n - 1][n - 1]);
    }
}
