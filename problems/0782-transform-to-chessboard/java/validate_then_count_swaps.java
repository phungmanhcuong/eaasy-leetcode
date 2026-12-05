class Solution {
    public int movesToChessboard(int[][] board) {
        int n = board.length;
        // 1. every 2 x 2 "rectangle" with a corner at (0, 0) must hold an even number of ones:
        //    each row is then equal to the first row or to its complement
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if ((board[0][0] ^ board[r][0] ^ board[0][c] ^ board[r][c]) != 0) {
                    return -1;
                }
            }
        }
        int rowOnes = 0; // ones in the first row
        int colOnes = 0; // ones in the first column
        int rowMisplaced = 0; // rows whose first cell differs from the pattern 0 1 0 1 ... (as counted below)
        int colMisplaced = 0;
        for (int i = 0; i < n; i++) {
            rowOnes += board[0][i];
            colOnes += board[i][0];
            if (board[i][0] == i % 2) {
                rowMisplaced++;
            }
            if (board[0][i] == i % 2) {
                colMisplaced++;
            }
        }
        // 2. the first row and the first column must be balanced
        if (rowOnes < n / 2 || rowOnes > (n + 1) / 2 || colOnes < n / 2 || colOnes > (n + 1) / 2) {
            return -1;
        }
        // 3. a swap repairs two misplaced lines, so the count used must be even
        if (n % 2 == 1) {
            if (colMisplaced % 2 == 1) {
                colMisplaced = n - colMisplaced; // only the other target pattern is reachable
            }
            if (rowMisplaced % 2 == 1) {
                rowMisplaced = n - rowMisplaced;
            }
        } else {
            colMisplaced = Math.min(colMisplaced, n - colMisplaced); // either target pattern: take the cheaper
            rowMisplaced = Math.min(rowMisplaced, n - rowMisplaced);
        }
        return (colMisplaced + rowMisplaced) / 2;
    }
}
