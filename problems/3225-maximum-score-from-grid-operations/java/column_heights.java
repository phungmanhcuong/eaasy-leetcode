class Solution {
    public long maximumScore(int[][] grid) {
        int n = grid.length;
        if (n == 1) {
            return 0;
        }
        long[][] pre = new long[n][n + 1]; // pre[j][t]: sum of column j, rows 0..t-1
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < n; i++) {
                pre[j][i + 1] = pre[j][i] + grid[i][j];
            }
        }
        long none = Long.MIN_VALUE / 4;
        // best[a][b]: columns before j fully scored; column j-1 has height a, column j height b
        long[][] best = new long[n + 1][n + 1];
        for (long[] row : best) {
            Arrays.fill(row, none);
        }
        for (int b = 0; b <= n; b++) {
            best[0][b] = 0; // nothing to the left of column 0 (like height 0)
        }
        for (int j = 0; j + 1 < n; j++) {
            long[][] next = new long[n + 1][n + 1];
            for (int b = 0; b <= n; b++) {
                long[] upTo = new long[n + 1]; // max over a <= c of best[a][b]
                long[] above = new long[n + 2]; // max over a > c of best[a][b] + white(j, b, a)
                long run = none;
                for (int a = 0; a <= n; a++) {
                    run = Math.max(run, best[a][b]);
                    upTo[a] = run;
                }
                above[n + 1] = none;
                above[n] = none;
                for (int a = n; a >= 1; a--) {
                    long v = best[a][b] == none ? none : best[a][b] + white(pre[j], b, a);
                    above[a - 1] = Math.max(above[a], v);
                }
                for (int c = 0; c <= n; c++) { // c: height of column j + 1
                    long left = upTo[c] == none ? none : upTo[c] + white(pre[j], b, c); // neighbours reach c
                    next[b][c] = Math.max(left, above[c]);
                }
            }
            best = next;
        }
        long ans = 0;
        for (int a = 0; a <= n; a++) {
            for (int b = 0; b <= n; b++) {
                if (best[a][b] != none) {
                    ans = Math.max(ans, best[a][b] + white(pre[n - 1], b, a)); // last column: no right neighbour
                }
            }
        }
        return ans;
    }

    /** Score of the white cells of a column with height h when a neighbour reaches down to t. */
    private long white(long[] colPre, int h, int t) {
        return t > h ? colPre[t] - colPre[h] : 0;
    }
}
