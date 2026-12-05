class Solution {
    public void solveSudoku(char[][] board) {
        solve(board, 0);
    }

    /** Fills the cells from index pos (row-major, 0..80) on; true when the board is complete. */
    private boolean solve(char[][] board, int pos) {
        if (pos == 81) {
            return true;
        }
        int r = pos / 9;
        int c = pos % 9;
        if (board[r][c] != '.') {
            return solve(board, pos + 1);
        }
        for (char d = '1'; d <= '9'; d++) {
            if (allowed(board, r, c, d)) {
                board[r][c] = d;
                if (solve(board, pos + 1)) {
                    return true;
                }
                board[r][c] = '.';
            }
        }
        return false;
    }

    private boolean allowed(char[][] board, int r, int c, char d) {
        for (int k = 0; k < 9; k++) {
            if (board[r][k] == d || board[k][c] == d) {
                return false;
            }
            if (board[r / 3 * 3 + k / 3][c / 3 * 3 + k % 3] == d) { // the k-th cell of the box
                return false;
            }
        }
        return true;
    }
}
