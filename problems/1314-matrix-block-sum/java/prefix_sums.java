class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] pre = new int[m + 1][n + 1]; // pre[r][c]: sum of the rectangle above and left of (r, c)
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                pre[r + 1][c + 1] = mat[r][c] + pre[r][c + 1] + pre[r + 1][c] - pre[r][c];
            }
        }
        int[][] res = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int r1 = Math.max(0, r - k); // keep the block inside the grid
                int c1 = Math.max(0, c - k);
                int r2 = Math.min(m, r + k + 1);
                int c2 = Math.min(n, c + k + 1);
                res[r][c] = pre[r2][c2] - pre[r1][c2] - pre[r2][c1] + pre[r1][c1];
            }
        }
        return res;
    }
}
