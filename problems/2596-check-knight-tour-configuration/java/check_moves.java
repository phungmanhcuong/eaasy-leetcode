class Solution {
    public boolean checkValidGrid(int[][] grid) {
        int n = grid.length;
        int[][] at = new int[n * n][]; // where each step happens
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                at[grid[r][c]] = new int[] {r, c};
            }
        }
        if (at[0][0] != 0 || at[0][1] != 0) {
            return false; // the knight starts at the top-left
        }
        for (int k = 1; k < n * n; k++) {
            int dr = Math.abs(at[k][0] - at[k - 1][0]);
            int dc = Math.abs(at[k][1] - at[k - 1][1]);
            if (dr * dc != 2) {
                return false; // a knight moves 1 and 2 squares
            }
        }
        return true;
    }
}
