class Solution {
    public int maximumRows(int[][] matrix, int numSelect) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[] rowMask = new int[m]; // the columns where each row has a 1
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (matrix[r][c] == 1) {
                    rowMask[r] |= 1 << c;
                }
            }
        }
        int best = 0;
        for (int chosen = 0; chosen < (1 << n); chosen++) {
            if (Integer.bitCount(chosen) != numSelect) {
                continue;
            }
            int covered = 0;
            for (int mask : rowMask) {
                if ((mask & chosen) == mask) {
                    covered++; // every 1 of this row is in a chosen column
                }
            }
            best = Math.max(best, covered);
        }
        return best;
    }
}
