class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int r = 0; r < n / 2; r++) { // one ring per pass, from the outside in
            for (int c = r; c < n - 1 - r; c++) {
                // the four cells that trade places under a quarter turn
                int tmp = matrix[r][c];
                matrix[r][c] = matrix[n - 1 - c][r]; // left side moves to the top
                matrix[n - 1 - c][r] = matrix[n - 1 - r][n - 1 - c]; // bottom moves to the left side
                matrix[n - 1 - r][n - 1 - c] = matrix[c][n - 1 - r]; // right side moves to the bottom
                matrix[c][n - 1 - r] = tmp; // top moves to the right side
            }
        }
    }
}
