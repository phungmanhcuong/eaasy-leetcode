class Solution {
    public int[][] modifiedMatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[] colMax = new int[n];
        Arrays.fill(colMax, Integer.MIN_VALUE);
        for (int[] row : matrix) {
            for (int j = 0; j < n; j++) {
                colMax[j] = Math.max(colMax[j], row[j]);
            }
        }
        int[][] res = new int[m][];
        for (int i = 0; i < m; i++) {
            res[i] = matrix[i].clone();
            for (int j = 0; j < n; j++) {
                if (res[i][j] == -1) {
                    res[i][j] = colMax[j];
                }
            }
        }
        return res;
    }
}
