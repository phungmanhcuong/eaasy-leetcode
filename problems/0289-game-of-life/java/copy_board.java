class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;
        int[][] old = new int[m][];
        for (int r = 0; r < m; r++) {
            old[r] = board[r].clone(); // the generation before this step
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int live = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int nr = r + dr;
                        int nc = c + dc;
                        if ((dr != 0 || dc != 0) && nr >= 0 && nr < m && nc >= 0 && nc < n) {
                            live += old[nr][nc];
                        }
                    }
                }
                board[r][c] = (live == 3 || (old[r][c] == 1 && live == 2)) ? 1 : 0;
            }
        }
    }
}
