class Solution {
    public int[][] imageSmoother(int[][] img) {
        int m = img.length;
        int n = img[0].length;
        int[][] pre = new int[m + 1][n + 1]; // pre[i][j]: sum of the rectangle of the first i rows and j columns
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                pre[i + 1][j + 1] = img[i][j] + pre[i][j + 1] + pre[i + 1][j] - pre[i][j];
            }
        }
        int[][] res = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int r1 = Math.max(0, r - 1);
                int c1 = Math.max(0, c - 1);
                int r2 = Math.min(m, r + 2); // exclusive
                int c2 = Math.min(n, c + 2);
                int sum = pre[r2][c2] - pre[r1][c2] - pre[r2][c1] + pre[r1][c1];
                res[r][c] = sum / ((r2 - r1) * (c2 - c1));
            }
        }
        return res;
    }
}
