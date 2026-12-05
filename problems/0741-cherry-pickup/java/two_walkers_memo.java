class Solution {
    private int[][] grid;
    private int n;
    private Integer[][][] memo;
    private static final int NONE = Integer.MIN_VALUE / 2;

    public int cherryPickup(int[][] grid) {
        this.grid = grid;
        n = grid.length;
        memo = new Integer[n][n][n];
        return Math.max(0, best(0, 0, 0));
    }

    /** Most cherries the two walkers still collect from (r1, c1) and (r2, c2), where c2 = r1 + c1 - r2. */
    private int best(int r1, int c1, int r2) {
        int c2 = r1 + c1 - r2;
        if (r1 >= n || c1 >= n || r2 >= n || c2 >= n || grid[r1][c1] < 0 || grid[r2][c2] < 0) {
            return NONE;
        }
        if (r1 == n - 1 && c1 == n - 1) {
            return grid[r1][c1]; // both are at the end (same number of steps)
        }
        if (memo[r1][c1][r2] != null) {
            return memo[r1][c1][r2];
        }
        int here = grid[r1][c1] + (r1 != r2 ? grid[r2][c2] : 0);
        int next = Math.max(
                Math.max(best(r1 + 1, c1, r2 + 1), best(r1 + 1, c1, r2)),
                Math.max(best(r1, c1 + 1, r2 + 1), best(r1, c1 + 1, r2)));
        int res = next <= NONE ? NONE : here + next;
        memo[r1][c1][r2] = res;
        return res;
    }
}
