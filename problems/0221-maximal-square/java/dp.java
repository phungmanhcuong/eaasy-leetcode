class Solution {
    public int maximalSquare(char[][] matrix) {
        int n = matrix[0].length;
        int[] side = new int[n + 1]; // side[c + 1]: largest square whose bottom-right corner is (r, c)
        int best = 0;
        for (char[] row : matrix) {
            int diagonal = 0; // the value of (r - 1, c - 1)
            for (int c = 0; c < n; c++) {
                int above = side[c + 1]; // the value of (r - 1, c), about to be overwritten
                if (row[c] == '1') {
                    // limited by the squares ending above, to the left and diagonally
                    side[c + 1] = 1 + Math.min(diagonal, Math.min(above, side[c]));
                    best = Math.max(best, side[c + 1]);
                } else {
                    side[c + 1] = 0;
                }
                diagonal = above;
            }
        }
        return best * best;
    }
}
