class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        place(n, 0, 0, 0, new ArrayList<>(), res);
        return res;
    }

    /**
     * cols: columns already used; diag / anti: columns attacked in the CURRENT row along the two diagonal
     * directions. Moving to the next row shifts the diagonal masks by one bit.
     */
    private void place(int n, int cols, int diag, int anti, List<Integer> queenBits, List<List<String>> res) {
        if (queenBits.size() == n) {
            List<String> board = new ArrayList<>();
            for (int bit : queenBits) {
                char[] line = new char[n];
                Arrays.fill(line, '.');
                line[Integer.numberOfTrailingZeros(bit)] = 'Q';
                board.add(new String(line));
            }
            res.add(board);
            return;
        }
        int free = ~(cols | diag | anti) & ((1 << n) - 1); // the columns still allowed in this row
        while (free != 0) {
            int bit = free & -free; // lowest free column
            free ^= bit;
            queenBits.add(bit);
            place(n, cols | bit, (diag | bit) << 1, (anti | bit) >> 1, queenBits, res);
            queenBits.remove(queenBits.size() - 1);
        }
    }
}
