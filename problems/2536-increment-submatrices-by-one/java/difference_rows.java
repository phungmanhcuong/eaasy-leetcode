class Solution {
    public int[][] rangeAddQueries(int n, int[][] queries) {
        int[][] diff = new int[n][n + 1]; // per row: +1 where an add starts, -1 just after it ends
        for (int[] q : queries) {
            for (int r = q[0]; r <= q[2]; r++) {
                diff[r][q[1]]++;
                diff[r][q[3] + 1]--;
            }
        }
        int[][] mat = new int[n][n];
        for (int r = 0; r < n; r++) {
            int run = 0;
            for (int c = 0; c < n; c++) {
                run += diff[r][c];
                mat[r][c] = run;
            }
        }
        return mat;
    }
}
