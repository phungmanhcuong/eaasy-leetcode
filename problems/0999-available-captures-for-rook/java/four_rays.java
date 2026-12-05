class Solution {
    public int numRookCaptures(char[][] board) {
        int n = board.length;
        int rookR = 0;
        int rookC = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'R') {
                    rookR = r;
                    rookC = c;
                }
            }
        }
        int captures = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] d : dirs) {
            int r = rookR + d[0];
            int c = rookC + d[1];
            while (r >= 0 && r < n && c >= 0 && c < n && board[r][c] == '.') {
                r += d[0]; // slide over empty squares
                c += d[1];
            }
            if (r >= 0 && r < n && c >= 0 && c < n && board[r][c] == 'p') {
                captures++; // the first piece met is a pawn (a bishop would block)
            }
        }
        return captures;
    }
}
