class Solution {
    private static final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}}; // right, down, left, up
    private static final long INF = Long.MAX_VALUE / 4;

    public int minCost(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        if (m == 1 && n == 1) {
            return grid[0][0];
        }
        long[][][] prev = null; // best[t - 1]
        long answer = INF;
        for (int t = 0; t <= k; t++) {
            long[][][] cur = new long[4][m][n];
            for (int d = 0; d < 4; d++) {
                for (long[] row : cur[d]) {
                    Arrays.fill(row, INF);
                }
                int dr = DIRS[d][0];
                int dc = DIRS[d][1];
                // visit cells so that the cell behind (r - dr, c - dc) comes first
                for (int i = 0; i < m; i++) {
                    int r = dr >= 0 ? i : m - 1 - i;
                    for (int j = 0; j < n; j++) {
                        int c = dc >= 0 ? j : n - 1 - j;
                        int pr = r - dr;
                        int pc = c - dc;
                        if (pr < 0 || pr >= m || pc < 0 || pc >= n) {
                            continue;
                        }
                        long from = cur[d][pr][pc]; // keep going straight
                        if (t == 0 && pr == 0 && pc == 0) {
                            from = Math.min(from, grid[0][0]); // the first move of the path
                        }
                        if (t > 0) {
                            for (int d2 = 0; d2 < 4; d2++) {
                                if (d2 != d) {
                                    from = Math.min(from, prev[d2][pr][pc]); // turn at the previous cell
                                }
                            }
                        }
                        if (from < INF) {
                            cur[d][r][c] = from + grid[r][c];
                        }
                    }
                }
                answer = Math.min(answer, cur[d][m - 1][n - 1]);
            }
            prev = cur;
        }
        return answer >= INF ? -1 : (int) answer;
    }
}
