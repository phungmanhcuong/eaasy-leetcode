class Solution {
    public boolean canMakeSquare(char[][] grid) {
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) { // the 2x2 square with top-left (r, c)
                int black = 0;
                for (int i = r; i < r + 2; i++) {
                    for (int j = c; j < c + 2; j++) {
                        if (grid[i][j] == 'B') {
                            black++;
                        }
                    }
                }
                if (black != 2) {
                    return true; // 3 or 4 of one colour: at most one change needed
                }
            }
        }
        return false;
    }
}
