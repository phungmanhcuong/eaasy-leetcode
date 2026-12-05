class Solution {
    public int maximalSquare(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] sum = new int[m + 1][n + 1]; // sum[r][c]: number of ones in the top-left r x c block
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                sum[r + 1][c + 1] = sum[r][c + 1] + sum[r + 1][c] - sum[r][c] + (matrix[r][c] - '0');
            }
        }
        int lo = 0;
        int hi = Math.min(m, n); // largest side for which an all-ones square exists
        while (lo < hi) {
            int mid = (lo + hi + 1) >>> 1;
            if (exists(sum, m, n, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo * lo;
    }

    private boolean exists(int[][] sum, int m, int n, int side) {
        for (int r = side; r <= m; r++) {
            for (int c = side; c <= n; c++) {
                int ones = sum[r][c] - sum[r - side][c] - sum[r][c - side] + sum[r - side][c - side];
                if (ones == side * side) {
                    return true;
                }
            }
        }
        return false;
    }
}
