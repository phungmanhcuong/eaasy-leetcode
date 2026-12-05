class Solution {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int maxBalance = m + n; // a path has m + n - 1 cells
        if ((m + n - 1) % 2 == 1 || grid[0][0] == ')' || grid[m - 1][n - 1] == '(') {
            return false; // an odd length or a wrong first/last bracket can never balance
        }
        boolean[][][] can = new boolean[m][n][maxBalance + 1]; // can[r][c][b]: some path reaches here with balance b
        can[0][0][1] = true;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (r == 0 && c == 0) {
                    continue;
                }
                int step = grid[r][c] == '(' ? 1 : -1;
                for (int b = 0; b <= maxBalance; b++) {
                    boolean from = (r > 0 && can[r - 1][c][b]) || (c > 0 && can[r][c - 1][b]);
                    int nb = b + step;
                    if (from && nb >= 0 && nb <= maxBalance) { // the balance may never go below 0
                        can[r][c][nb] = true;
                    }
                }
            }
        }
        return can[m - 1][n - 1][0];
    }
}
