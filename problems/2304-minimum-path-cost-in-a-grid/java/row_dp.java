class Solution {
    public int minPathCost(int[][] grid, int[][] moveCost) {
        int m = grid.length;
        int n = grid[0].length;
        int[] cost = grid[0].clone(); // cheapest path ending at each cell of the current row
        for (int r = 1; r < m; r++) {
            int[] next = new int[n];
            Arrays.fill(next, Integer.MAX_VALUE);
            for (int a = 0; a < n; a++) {
                int from = grid[r - 1][a]; // move costs are indexed by the cell's value
                for (int b = 0; b < n; b++) {
                    next[b] = Math.min(next[b], cost[a] + moveCost[from][b] + grid[r][b]);
                }
            }
            cost = next;
        }
        int best = Integer.MAX_VALUE;
        for (int c : cost) {
            best = Math.min(best, c);
        }
        return best;
    }
}
