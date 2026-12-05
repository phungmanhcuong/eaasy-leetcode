class Solution {
    public int maximalRectangle(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] width = new int[m][n]; // width[r][c]: consecutive 1s ending at (r, c), going left
        int best = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (matrix[r][c] == '0') {
                    continue;
                }
                width[r][c] = c == 0 ? 1 : width[r][c - 1] + 1;
                // rectangles whose bottom-right corner is (r, c): grow upwards, the width can only shrink
                int w = width[r][c];
                for (int top = r; top >= 0 && width[top][c] > 0; top--) {
                    w = Math.min(w, width[top][c]);
                    best = Math.max(best, w * (r - top + 1));
                }
            }
        }
        return best;
    }
}
