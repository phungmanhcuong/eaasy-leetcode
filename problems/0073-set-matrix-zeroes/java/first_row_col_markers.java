class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        // the first row and column will hold the markers, so remember what they need for themselves
        boolean firstRowZero = false;
        boolean firstColZero = false;
        for (int c = 0; c < n; c++) {
            firstRowZero |= matrix[0][c] == 0;
        }
        for (int r = 0; r < m; r++) {
            firstColZero |= matrix[r][0] == 0;
        }
        // mark: a zero at (r, c) is recorded at the head of its row and of its column
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                if (matrix[r][c] == 0) {
                    matrix[r][0] = 0;
                    matrix[0][c] = 0;
                }
            }
        }
        // apply the markers to the inner cells
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                if (matrix[r][0] == 0 || matrix[0][c] == 0) {
                    matrix[r][c] = 0;
                }
            }
        }
        // finally the first row and column themselves
        if (firstRowZero) {
            Arrays.fill(matrix[0], 0);
        }
        if (firstColZero) {
            for (int r = 0; r < m; r++) {
                matrix[r][0] = 0;
            }
        }
    }
}
