class Solution {
    public int[][] constructProductMatrix(int[][] grid) {
        final int mod = 12345;
        int n = grid.length;
        int m = grid[0].length;
        int[][] res = new int[n][m];
        long before = 1; // product of all cells before this one (row by row)
        for (int i = 0; i < n * m; i++) {
            res[i / m][i % m] = (int) before;
            before = before * (grid[i / m][i % m] % mod) % mod;
        }
        long after = 1; // product of all cells after this one
        for (int i = n * m - 1; i >= 0; i--) {
            res[i / m][i % m] = (int) (res[i / m][i % m] * after % mod);
            after = after * (grid[i / m][i % m] % mod) % mod;
        }
        return res;
    }
}
