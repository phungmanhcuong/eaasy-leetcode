class Solution {
    private int[][] grid;
    private int paths;

    public int uniquePathsIII(int[][] grid) {
        this.grid = grid;
        paths = 0;
        int toVisit = 0; // every cell that is not an obstacle, the start and the end included
        int startR = 0;
        int startC = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] != -1) {
                    toVisit++;
                }
                if (grid[r][c] == 1) {
                    startR = r;
                    startC = c;
                }
            }
        }
        walk(startR, startC, toVisit);
        return paths;
    }

    private void walk(int r, int c, int remaining) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == -1) {
            return; // outside, an obstacle, or a cell already on the path
        }
        if (grid[r][c] == 2) {
            if (remaining == 1) {
                paths++; // the end is the last unvisited cell
            }
            return; // the walk stops at the end either way
        }
        int saved = grid[r][c];
        grid[r][c] = -1; // mark as used
        walk(r + 1, c, remaining - 1);
        walk(r - 1, c, remaining - 1);
        walk(r, c + 1, remaining - 1);
        walk(r, c - 1, remaining - 1);
        grid[r][c] = saved; // undo
    }
}
