class Solution {
    public int[][] restoreMatrix(int[] rowSum, int[] colSum) {
        int m = rowSum.length;
        int n = colSum.length;
        int[] rowLeft = rowSum.clone(); // what each row still needs
        int[] colLeft = colSum.clone(); // what each column still needs
        int[][] res = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int v = Math.min(rowLeft[r], colLeft[c]); // as much as both still allow
                res[r][c] = v;
                rowLeft[r] -= v;
                colLeft[c] -= v;
            }
        }
        return res;
    }
}
