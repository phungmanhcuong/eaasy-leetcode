class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            boolean[] inRow = new boolean[n + 1];
            boolean[] inCol = new boolean[n + 1];
            for (int j = 0; j < n; j++) {
                int a = matrix[i][j];
                int b = matrix[j][i];
                if (inRow[a] || inCol[b]) {
                    return false; // a repeat means some number is missing
                }
                inRow[a] = true;
                inCol[b] = true;
            }
        }
        return true;
    }
}
