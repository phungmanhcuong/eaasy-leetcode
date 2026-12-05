class Solution {
    public int totalNQueens(int n) {
        return count(n, 0, 0, 0, 0);
    }

    private int count(int n, int row, int cols, int diag, int anti) {
        if (row == n) {
            return 1;
        }
        int total = 0;
        int free = ~(cols | diag | anti) & ((1 << n) - 1); // columns allowed in this row
        while (free != 0) {
            int bit = free & -free;
            free ^= bit;
            total += count(n, row + 1, cols | bit, (diag | bit) << 1, (anti | bit) >> 1);
        }
        return total;
    }
}
