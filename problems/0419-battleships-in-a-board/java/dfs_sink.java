class Solution {
    public int countBattleships(char[][] board) {
        int count = 0;
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (board[r][c] == 'X') {
                    count++;
                    sink(board, r, c); // remove the whole ship so that it is not counted again
                }
            }
        }
        return count;
    }

    private void sink(char[][] board, int r, int c) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != 'X') {
            return;
        }
        board[r][c] = '.';
        sink(board, r + 1, c);
        sink(board, r, c + 1); // scanning order: the rest of a ship can only be below or to the right
    }
}
