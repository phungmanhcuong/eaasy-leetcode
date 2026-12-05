class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int live = 0; // live neighbours, read from bit 0: the state BEFORE this step
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int nr = r + dr;
                        int nc = c + dc;
                        if ((dr != 0 || dc != 0) && nr >= 0 && nr < m && nc >= 0 && nc < n) {
                            live += board[nr][nc] & 1;
                        }
                    }
                }
                boolean alive = (board[r][c] & 1) == 1;
                if (live == 3 || (alive && live == 2)) {
                    board[r][c] |= 2; // bit 1: the cell lives in the next generation
                }
            }
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                board[r][c] >>= 1; // drop the old state, keep the new one
            }
        }
    }
}
