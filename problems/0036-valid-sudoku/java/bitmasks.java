class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] rows = new int[9]; // bit d of rows[r] is set when digit d + 1 was seen in row r
        int[] cols = new int[9];
        int[] boxes = new int[9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    continue;
                }
                int bit = 1 << (board[r][c] - '1');
                int b = r / 3 * 3 + c / 3; // boxes are numbered 0..8, row by row
                if ((rows[r] & bit) != 0 || (cols[c] & bit) != 0 || (boxes[b] & bit) != 0) {
                    return false;
                }
                rows[r] |= bit;
                cols[c] |= bit;
                boxes[b] |= bit;
            }
        }
        return true;
    }
}
