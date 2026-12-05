class Solution {
    public int maxScore(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        long best = Long.MIN_VALUE;
        for (int r = 0; r < m; r++) { // runs inside one row
            long end1 = grid[r][0]; // best run ending here, any length
            long end2 = Long.MIN_VALUE; // best run ending here, length >= 2
            for (int c = 1; c < n; c++) {
                end2 = Math.max(end2 == Long.MIN_VALUE ? Long.MIN_VALUE : end2, end1) + grid[r][c];
                end1 = Math.max(end1, 0) + grid[r][c];
                best = Math.max(best, end2);
            }
        }
        for (int c = 0; c < n; c++) { // runs inside one column
            long end1 = grid[0][c];
            long end2 = Long.MIN_VALUE;
            for (int r = 1; r < m; r++) {
                end2 = Math.max(end2, end1) + grid[r][c];
                end1 = Math.max(end1, 0) + grid[r][c];
                best = Math.max(best, end2);
            }
        }
        for (int r = 1; r + 1 < m; r++) { // a single cell away from the border
            for (int c = 1; c + 1 < n; c++) {
                best = Math.max(best, grid[r][c]);
            }
        }
        return (int) best;
    }
}
