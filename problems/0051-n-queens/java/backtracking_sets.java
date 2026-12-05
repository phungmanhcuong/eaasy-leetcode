class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        place(0, n, new int[n], new boolean[n], new boolean[2 * n], new boolean[2 * n], res);
        return res;
    }

    /** queenCol[r] is the column of the queen in row r, for the rows above `row`. */
    private void place(int row, int n, int[] queenCol, boolean[] cols, boolean[] diag, boolean[] anti,
            List<List<String>> res) {
        if (row == n) {
            List<String> board = new ArrayList<>();
            for (int c : queenCol) {
                char[] line = new char[n];
                Arrays.fill(line, '.');
                line[c] = 'Q';
                board.add(new String(line));
            }
            res.add(board);
            return;
        }
        for (int col = 0; col < n; col++) {
            int d = row - col + n; // constant along a "\" diagonal (shifted to be non-negative)
            int a = row + col; // constant along a "/" diagonal
            if (cols[col] || diag[d] || anti[a]) {
                continue;
            }
            cols[col] = diag[d] = anti[a] = true;
            queenCol[row] = col;
            place(row + 1, n, queenCol, cols, diag, anti, res);
            cols[col] = diag[d] = anti[a] = false;
        }
    }
}
