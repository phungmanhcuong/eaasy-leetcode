class Solution {
    public int maxSum(int[][] grid) {
        int best = 0;
        for (int r = 0; r + 2 < grid.length; r++) {
            for (int c = 0; c + 2 < grid[0].length; c++) {
                int sum = grid[r][c] + grid[r][c + 1] + grid[r][c + 2] // top row
                    + grid[r + 1][c + 1] // middle
                    + grid[r + 2][c] + grid[r + 2][c + 1] + grid[r + 2][c + 2]; // bottom row
                best = Math.max(best, sum);
            }
        }
        return best;
    }
}
