class Solution {
    public int islandPerimeter(int[][] grid) {
        int land = 0;
        int shared = 0; // edges between two land cells
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) {
                    land++;
                    if (r > 0 && grid[r - 1][c] == 1) {
                        shared++; // look only up and left: every shared edge is seen once
                    }
                    if (c > 0 && grid[r][c - 1] == 1) {
                        shared++;
                    }
                }
            }
        }
        return 4 * land - 2 * shared; // a shared edge removes one side from each of its two cells
    }
}
