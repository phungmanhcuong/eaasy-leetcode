class Solution {
    public int countSquares(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] size = new int[m][n]; // largest all-ones square with (r, c) as its bottom-right corner
        int total = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (matrix[r][c] == 0) {
                    continue;
                }
                if (r == 0 || c == 0) {
                    size[r][c] = 1;
                } else {
                    size[r][c] = 1 + Math.min(size[r - 1][c - 1], Math.min(size[r - 1][c], size[r][c - 1]));
                }
                total += size[r][c]; // squares of side 1 .. size end at this corner
            }
        }
        return total;
    }
}
