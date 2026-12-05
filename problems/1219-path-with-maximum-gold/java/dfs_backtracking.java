class Solution {
    private int[][] grid;

    public int getMaximumGold(int[][] grid) {
        this.grid = new int[grid.length][];
        for (int r = 0; r < grid.length; r++) {
            this.grid[r] = grid[r].clone();
        }
        int best = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                best = Math.max(best, collect(r, c)); // every gold cell may be the start
            }
        }
        return best;
    }

    /** Most gold on a path that starts at (r, c) and uses only cells not on the current path. */
    private int collect(int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == 0) {
            return 0;
        }
        int gold = grid[r][c];
        grid[r][c] = 0; // on the path: may not be entered again
        int rest = Math.max(Math.max(collect(r + 1, c), collect(r - 1, c)), Math.max(collect(r, c + 1), collect(r, c - 1)));
        grid[r][c] = gold; // back off: free again for other paths
        return gold + rest;
    }
}
