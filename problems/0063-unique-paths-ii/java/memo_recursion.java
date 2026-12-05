class Solution {
    private int[][] grid;
    private Integer[][] memo;

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        grid = obstacleGrid;
        memo = new Integer[grid.length][grid[0].length];
        return paths(grid.length - 1, grid[0].length - 1);
    }

    /** Number of paths from the start to cell (r, c). */
    private int paths(int r, int c) {
        if (r < 0 || c < 0 || grid[r][c] == 1) {
            return 0;
        }
        if (r == 0 && c == 0) {
            return 1;
        }
        if (memo[r][c] == null) {
            memo[r][c] = paths(r - 1, c) + paths(r, c - 1);
        }
        return memo[r][c];
    }
}
