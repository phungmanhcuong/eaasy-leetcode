class Solution {
    private final int[] rows = new int[9]; // bit d set: digit d + 1 is used in that row
    private final int[] cols = new int[9];
    private final int[] boxes = new int[9];
    private char[][] board;

    public void solveSudoku(char[][] board) {
        this.board = board;
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    flip(r, c, board[r][c] - '1');
                }
            }
        }
        solve();
    }

    private void flip(int r, int c, int d) {
        int bit = 1 << d;
        rows[r] ^= bit;
        cols[c] ^= bit;
        boxes[r / 3 * 3 + c / 3] ^= bit;
    }

    private boolean solve() {
        // pick the empty cell with the fewest possible digits
        int bestR = -1;
        int bestC = -1;
        int bestMask = 0;
        int bestCount = 10;
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    continue;
                }
                int mask = ~(rows[r] | cols[c] | boxes[r / 3 * 3 + c / 3]) & 0x1FF; // free digits
                int count = Integer.bitCount(mask);
                if (count < bestCount) {
                    bestCount = count;
                    bestR = r;
                    bestC = c;
                    bestMask = mask;
                }
            }
        }
        if (bestR == -1) {
            return true; // no empty cell: solved
        }
        for (int mask = bestMask; mask != 0; mask &= mask - 1) { // each set bit, lowest first
            int d = Integer.numberOfTrailingZeros(mask);
            board[bestR][bestC] = (char) ('1' + d);
            flip(bestR, bestC, d);
            if (solve()) {
                return true;
            }
            flip(bestR, bestC, d); // undo
        }
        board[bestR][bestC] = '.';
        return false; // bestCount == 0 lands here at once: a dead end
    }
}
