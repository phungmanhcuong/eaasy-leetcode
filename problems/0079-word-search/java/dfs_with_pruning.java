class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        if (word.length() > m * n) {
            return false;
        }
        // 1. the board must hold every letter often enough
        int[] have = new int[128];
        for (char[] row : board) {
            for (char ch : row) {
                have[ch]++;
            }
        }
        int[] need = new int[128];
        for (char ch : word.toCharArray()) {
            if (++need[ch] > have[ch]) {
                return false;
            }
        }
        // 2. start from the end whose letter is rarer on the board: fewer starting cells
        if (have[word.charAt(0)] > have[word.charAt(word.length() - 1)]) {
            word = new StringBuilder(word).reverse().toString();
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (search(board, word, 0, r, c)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean search(char[][] board, String word, int k, int r, int c) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(k)) {
            return false;
        }
        if (k == word.length() - 1) {
            return true;
        }
        char saved = board[r][c];
        board[r][c] = '#';
        boolean found = search(board, word, k + 1, r + 1, c)
                || search(board, word, k + 1, r - 1, c)
                || search(board, word, k + 1, r, c + 1)
                || search(board, word, k + 1, r, c - 1);
        board[r][c] = saved;
        return found;
    }
}
