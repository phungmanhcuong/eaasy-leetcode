class Solution {
    public int[][] cyclicShift(int n, int[][] grid, int[] rowShift, int[] colShift) {
        int[][] rows = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                rows[i][j] = grid[i][(j + rowShift[i]) % n]; // left shift: column j takes the value k places to its right
            }
        }
        int[][] res = new int[n][n];
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < n; i++) {
                res[i][j] = rows[(i + colShift[j]) % n][j]; // upward shift
            }
        }
        return res;
    }
}
