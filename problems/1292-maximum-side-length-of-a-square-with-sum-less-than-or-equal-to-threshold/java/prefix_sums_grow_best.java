class Solution {
    public int maxSideLength(int[][] mat, int threshold) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] pre = new int[m + 1][n + 1]; // pre[r][c]: sum of the rectangle above and left of (r, c)
        int best = 0;
        for (int r = 1; r <= m; r++) {
            for (int c = 1; c <= n; c++) {
                pre[r][c] = mat[r - 1][c - 1] + pre[r - 1][c] + pre[r][c - 1] - pre[r - 1][c - 1];
                int k = best + 1; // only a square larger than the best can improve the answer
                if (r >= k && c >= k) {
                    int sum = pre[r][c] - pre[r - k][c] - pre[r][c - k] + pre[r - k][c - k];
                    if (sum <= threshold) {
                        best = k;
                    }
                }
            }
        }
        return best;
    }
}
