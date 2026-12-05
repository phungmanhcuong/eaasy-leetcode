class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid[0].length;
        int[] cost = new int[n]; // cost[c]: cheapest path to column c of the current row
        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[0] = 0; // lets the first cell be handled like every other one
        for (int[] row : grid) {
            cost[0] += row[0]; // first column: only from above
            for (int c = 1; c < n; c++) {
                cost[c] = Math.min(cost[c], cost[c - 1]) + row[c]; // from above or from the left
            }
        }
        return cost[n - 1];
    }
}
