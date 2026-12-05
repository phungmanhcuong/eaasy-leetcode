class Solution {
    public int minCost(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        long inf = Long.MAX_VALUE / 4;
        Integer[] cells = new Integer[m * n]; // cells sorted by value, largest first
        for (int i = 0; i < m * n; i++) {
            cells[i] = i;
        }
        Arrays.sort(cells, (a, b) -> Integer.compare(grid[b / n][b % n], grid[a / n][a % n]));
        long[][] best = walk(grid, null, inf); // no teleports yet
        for (int t = 1; t <= k; t++) {
            long[][] tele = new long[m][n]; // the best cost of any cell with an equal or larger value
            long run = inf;
            int i = 0;
            while (i < cells.length) {
                int j = i;
                int v = grid[cells[i] / n][cells[i] % n];
                while (j < cells.length && grid[cells[j] / n][cells[j] % n] == v) {
                    run = Math.min(run, best[cells[j] / n][cells[j] % n]); // equal values can reach each other
                    j++;
                }
                for (int x = i; x < j; x++) {
                    tele[cells[x] / n][cells[x] % n] = run;
                }
                i = j;
            }
            best = walk(grid, tele, inf);
        }
        return (int) best[m - 1][n - 1];
    }

    /** Right/down moves on top of the given starting costs (or from (0, 0) only). */
    private long[][] walk(int[][] grid, long[][] start, long inf) {
        int m = grid.length;
        int n = grid[0].length;
        long[][] best = new long[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                long v = start == null ? (i == 0 && j == 0 ? 0 : inf) : start[i][j];
                if (i > 0) {
                    v = Math.min(v, best[i - 1][j] + grid[i][j]); // pay the cell you enter
                }
                if (j > 0) {
                    v = Math.min(v, best[i][j - 1] + grid[i][j]);
                }
                best[i][j] = v;
            }
        }
        return best;
    }
}
