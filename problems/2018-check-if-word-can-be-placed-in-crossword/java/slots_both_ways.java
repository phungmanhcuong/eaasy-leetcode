class Solution {
    public boolean placeWordInCrossword(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        int len = word.length();
        String rev = new StringBuilder(word).reverse().toString();
        for (int r = 0; r < m; r++) { // horizontal slots
            int c = 0;
            while (c < n) {
                if (board[r][c] == '#') {
                    c++;
                    continue;
                }
                int start = c;
                while (c < n && board[r][c] != '#') {
                    c++;
                }
                if (c - start == len && (fits(board, word, r, start, 0, 1) || fits(board, rev, r, start, 0, 1))) {
                    return true;
                }
            }
        }
        for (int c = 0; c < n; c++) { // vertical slots
            int r = 0;
            while (r < m) {
                if (board[r][c] == '#') {
                    r++;
                    continue;
                }
                int start = r;
                while (r < m && board[r][c] != '#') {
                    r++;
                }
                if (r - start == len && (fits(board, word, start, c, 1, 0) || fits(board, rev, start, c, 1, 0))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean fits(char[][] board, String w, int r, int c, int dr, int dc) {
        for (int i = 0; i < w.length(); i++) {
            char cell = board[r + i * dr][c + i * dc];
            if (cell != ' ' && cell != w.charAt(i)) {
                return false; // a different letter is already there
            }
        }
        return true;
    }
}
