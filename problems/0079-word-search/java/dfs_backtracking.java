class Solution {
    public boolean exist(char[][] board, String word) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (search(board, word, 0, r, c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Can word[k..] be spelled starting at cell (r, c)? */
    private boolean search(char[][] board, String word, int k, int r, int c) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(k)) {
            return false; // off the board, wrong letter, or a cell already on the path ('#')
        }
        if (k == word.length() - 1) {
            return true;
        }
        char saved = board[r][c];
        board[r][c] = '#'; // mark the cell as used on the current path
        boolean found = search(board, word, k + 1, r + 1, c)
                || search(board, word, k + 1, r - 1, c)
                || search(board, word, k + 1, r, c + 1)
                || search(board, word, k + 1, r, c - 1);
        board[r][c] = saved; // undo: another path may use this cell
        return found;
    }
}
