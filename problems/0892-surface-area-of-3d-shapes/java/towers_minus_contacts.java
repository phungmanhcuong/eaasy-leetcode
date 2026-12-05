class Solution {
    public int surfaceArea(int[][] grid) {
        int n = grid.length;
        int area = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                int h = grid[r][c];
                if (h > 0) {
                    area += 4 * h + 2; // four sides of height h, plus top and bottom
                }
                // the faces glued to the tower below and to the right are hidden on both towers
                if (r + 1 < n) {
                    area -= 2 * Math.min(h, grid[r + 1][c]);
                }
                if (c + 1 < grid[r].length) {
                    area -= 2 * Math.min(h, grid[r][c + 1]);
                }
            }
        }
        return area;
    }
}
