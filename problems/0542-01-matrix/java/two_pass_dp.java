class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int far = m + n; // larger than any real distance
        int[][] dist = new int[m][n];
        for (int r = 0; r < m; r++) { // pass 1: the nearest zero reached by moving only down and right
            for (int c = 0; c < n; c++) {
                if (mat[r][c] == 0) {
                    continue;
                }
                int up = r > 0 ? dist[r - 1][c] : far;
                int left = c > 0 ? dist[r][c - 1] : far;
                dist[r][c] = Math.min(up, left) + 1;
            }
        }
        for (int r = m - 1; r >= 0; r--) { // pass 2: also allow coming from below and from the right
            for (int c = n - 1; c >= 0; c--) {
                if (mat[r][c] == 0) {
                    continue;
                }
                int down = r + 1 < m ? dist[r + 1][c] : far;
                int right = c + 1 < n ? dist[r][c + 1] : far;
                dist[r][c] = Math.min(dist[r][c], Math.min(down, right) + 1);
            }
        }
        return dist;
    }
}
