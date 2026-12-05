class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] res = new int[m * n];
        int k = 0;
        for (int d = 0; d < m + n - 1; d++) { // the diagonal with r + c == d
            int rLow = Math.max(0, d - (n - 1)); // smallest row on this diagonal
            int rHigh = Math.min(m - 1, d); // largest row on this diagonal
            if (d % 2 == 0) {
                for (int r = rHigh; r >= rLow; r--) { // even diagonals run upwards
                    res[k++] = mat[r][d - r];
                }
            } else {
                for (int r = rLow; r <= rHigh; r++) { // odd diagonals run downwards
                    res[k++] = mat[r][d - r];
                }
            }
        }
        return res;
    }
}
