class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;
        if (m * n != r * c) {
            return mat; // the reshape is not possible
        }
        int[][] res = new int[r][c];
        for (int k = 0; k < m * n; k++) {
            res[k / c][k % c] = mat[k / n][k % n]; // the k-th cell in reading order, in both shapes
        }
        return res;
    }
}
