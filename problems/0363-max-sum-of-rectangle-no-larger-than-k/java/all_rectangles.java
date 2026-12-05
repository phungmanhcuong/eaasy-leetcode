class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] sum = new int[m + 1][n + 1]; // 2-D prefix sums (problem 304)
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                sum[r + 1][c + 1] = sum[r][c + 1] + sum[r + 1][c] - sum[r][c] + matrix[r][c];
            }
        }
        int best = Integer.MIN_VALUE;
        for (int r1 = 0; r1 < m; r1++) {
            for (int r2 = r1 + 1; r2 <= m; r2++) {
                for (int c1 = 0; c1 < n; c1++) {
                    for (int c2 = c1 + 1; c2 <= n; c2++) {
                        int s = sum[r2][c2] - sum[r1][c2] - sum[r2][c1] + sum[r1][c1];
                        if (s <= k && s > best) {
                            best = s;
                        }
                    }
                }
            }
        }
        return best;
    }
}
