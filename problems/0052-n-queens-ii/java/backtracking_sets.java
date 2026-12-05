class Solution {
    public int totalNQueens(int n) {
        return count(0, n, new boolean[n], new boolean[2 * n], new boolean[2 * n]);
    }

    private int count(int row, int n, boolean[] cols, boolean[] diag, boolean[] anti) {
        if (row == n) {
            return 1;
        }
        int total = 0;
        for (int col = 0; col < n; col++) {
            int d = row - col + n;
            int a = row + col;
            if (cols[col] || diag[d] || anti[a]) {
                continue;
            }
            cols[col] = diag[d] = anti[a] = true;
            total += count(row + 1, n, cols, diag, anti);
            cols[col] = diag[d] = anti[a] = false;
        }
        return total;
    }
}
