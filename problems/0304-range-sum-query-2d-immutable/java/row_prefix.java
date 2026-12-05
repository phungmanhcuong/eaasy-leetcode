class NumMatrix {
    private final int[][] rowPrefix; // rowPrefix[r][c]: sum of the first c values of row r

    public NumMatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        rowPrefix = new int[m][n + 1];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                rowPrefix[r][c + 1] = rowPrefix[r][c] + matrix[r][c];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        int total = 0;
        for (int r = row1; r <= row2; r++) {
            total += rowPrefix[r][col2 + 1] - rowPrefix[r][col1]; // one 1-D range sum per row
        }
        return total;
    }
}
