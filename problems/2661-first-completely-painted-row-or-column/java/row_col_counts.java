class Solution {
    public int firstCompleteIndex(int[] arr, int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] rowOf = new int[m * n + 1];
        int[] colOf = new int[m * n + 1];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                rowOf[mat[r][c]] = r;
                colOf[mat[r][c]] = c;
            }
        }
        int[] rowPainted = new int[m];
        int[] colPainted = new int[n];
        for (int i = 0; i < arr.length; i++) {
            int v = arr[i];
            if (++rowPainted[rowOf[v]] == n || ++colPainted[colOf[v]] == m) {
                return i; // a whole row or column is painted
            }
        }
        return -1;
    }
}
