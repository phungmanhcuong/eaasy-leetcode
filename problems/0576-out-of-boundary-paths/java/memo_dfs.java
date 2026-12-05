class Solution {
    private static final int MOD = 1_000_000_007;
    private int m;
    private int n;
    private Integer[][][] memo;

    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        this.m = m;
        this.n = n;
        memo = new Integer[m][n][maxMove + 1];
        return count(startRow, startColumn, maxMove);
    }

    /** Number of ways to leave the grid from (r, c) with at most `left` moves. */
    private int count(int r, int c, int left) {
        if (r < 0 || r >= m || c < 0 || c >= n) {
            return 1; // already outside: one finished path
        }
        if (left == 0) {
            return 0;
        }
        if (memo[r][c][left] != null) {
            return memo[r][c][left];
        }
        long res = (long) count(r + 1, c, left - 1) + count(r - 1, c, left - 1)
                + count(r, c + 1, left - 1) + count(r, c - 1, left - 1);
        memo[r][c][left] = (int) (res % MOD);
        return memo[r][c][left];
    }
}
