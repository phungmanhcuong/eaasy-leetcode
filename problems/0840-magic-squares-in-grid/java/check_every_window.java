class Solution {
    public int numMagicSquaresInside(int[][] grid) {
        int count = 0;
        for (int r = 0; r + 2 < grid.length; r++) {
            for (int c = 0; c + 2 < grid[0].length; c++) {
                if (isMagic(grid, r, c)) {
                    count++;
                }
            }
        }
        return count;
    }

    private boolean isMagic(int[][] g, int r, int c) {
        if (g[r + 1][c + 1] != 5) {
            return false; // the centre of every 3 x 3 magic square of 1..9 is 5
        }
        boolean[] seen = new boolean[10];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int v = g[r + i][c + j];
                if (v < 1 || v > 9 || seen[v]) {
                    return false; // the digits 1..9, each exactly once
                }
                seen[v] = true;
            }
        }
        for (int i = 0; i < 3; i++) {
            if (g[r + i][c] + g[r + i][c + 1] + g[r + i][c + 2] != 15) {
                return false; // row i
            }
            if (g[r][c + i] + g[r + 1][c + i] + g[r + 2][c + i] != 15) {
                return false; // column i
            }
        }
        return g[r][c] + g[r + 2][c + 2] == 10 && g[r][c + 2] + g[r + 2][c] == 10; // diagonals (the centre is 5)
    }
}
