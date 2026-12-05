class Solution {
    public int countBattleships(char[][] board) {
        int count = 0;
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (board[r][c] != 'X') {
                    continue;
                }
                boolean partAbove = r > 0 && board[r - 1][c] == 'X';
                boolean partLeft = c > 0 && board[r][c - 1] == 'X';
                if (!partAbove && !partLeft) {
                    count++; // the first cell of a ship: nothing of it lies above or to the left
                }
            }
        }
        return count;
    }
}
