class Solution {
    public boolean checkMove(char[][] board, int rMove, int cMove, char color) {
        char other = color == 'B' ? 'W' : 'B';
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) {
                    continue;
                }
                int r = rMove + dr;
                int c = cMove + dc;
                int between = 0; // opposite-colour cells passed so far
                while (r >= 0 && r < 8 && c >= 0 && c < 8 && board[r][c] == other) {
                    r += dr;
                    c += dc;
                    between++;
                }
                if (between > 0 && r >= 0 && r < 8 && c >= 0 && c < 8 && board[r][c] == color) {
                    return true; // a good line: our colour, the other colour, ..., our colour
                }
            }
        }
        return false;
    }
}
