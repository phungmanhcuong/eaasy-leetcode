class Solution {
    public int[][] minAbsDiff(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] res = new int[m - k + 1][n - k + 1];
        for (int i = 0; i + k <= m; i++) {
            for (int j = 0; j + k <= n; j++) {
                int[] vals = new int[k * k];
                int t = 0;
                for (int a = i; a < i + k; a++) {
                    for (int b = j; b < j + k; b++) {
                        vals[t++] = grid[a][b];
                    }
                }
                Arrays.sort(vals);
                int best = Integer.MAX_VALUE;
                for (int x = 1; x < vals.length; x++) {
                    if (vals[x] != vals[x - 1]) { // only different values count
                        best = Math.min(best, vals[x] - vals[x - 1]);
                    }
                }
                res[i][j] = best == Integer.MAX_VALUE ? 0 : best;
            }
        }
        return res;
    }
}
