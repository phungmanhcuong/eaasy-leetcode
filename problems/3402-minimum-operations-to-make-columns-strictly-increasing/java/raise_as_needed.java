class Solution {
    public int minimumOperations(int[][] grid) {
        int ops = 0;
        for (int j = 0; j < grid[0].length; j++) {
            int prev = grid[0][j];
            for (int i = 1; i < grid.length; i++) {
                int need = Math.max(grid[i][j], prev + 1); // at least one more than the cell above
                ops += need - grid[i][j];
                prev = need;
            }
        }
        return ops;
    }
}
