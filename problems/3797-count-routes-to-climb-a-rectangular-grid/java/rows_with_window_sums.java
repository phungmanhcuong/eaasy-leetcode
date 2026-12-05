class Solution {
    private static final long MOD = 1_000_000_007L;

    public int numberOfRoutes(String[] grid, int d) {
        int n = grid.length;
        int m = grid[0].length();
        int up = (int) Math.sqrt((double) d * d - 1); // largest column shift when moving one row up
        while ((long) (up + 1) * (up + 1) <= (long) d * d - 1) {
            up++;
        }
        while ((long) up * up > (long) d * d - 1) {
            up--;
        }
        long[] arrive = new long[m]; // routes that just reached each cell of this row
        for (int j = 0; j < m; j++) {
            arrive[j] = grid[n - 1].charAt(j) == '.' ? 1 : 0; // any open bottom cell is a start
        }
        for (int r = n - 1; ; r--) {
            long[] pre = prefix(arrive);
            long[] ready = new long[m]; // routes standing here, free to go up (or to stop in the top row)
            for (int j = 0; j < m; j++) {
                if (grid[r].charAt(j) != '.') {
                    continue;
                }
                long side = range(pre, j - d, j + d) - arrive[j]; // one sideways move from another cell
                ready[j] = ((arrive[j] + side) % MOD + MOD) % MOD;
            }
            if (r == 0) {
                long total = 0;
                for (long v : ready) {
                    total = (total + v) % MOD;
                }
                return (int) total;
            }
            long[] pr = prefix(ready);
            long[] next = new long[m];
            for (int j = 0; j < m; j++) {
                if (grid[r - 1].charAt(j) == '.') {
                    next[j] = range(pr, j - up, j + up); // one move up, shifting at most `up` columns
                }
            }
            arrive = next;
        }
    }

    private long[] prefix(long[] a) {
        long[] p = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) {
            p[i + 1] = (p[i] + a[i]) % MOD;
        }
        return p;
    }

    private long range(long[] p, int lo, int hi) { // sum of a[lo .. hi], clipped to the row
        lo = Math.max(lo, 0);
        hi = Math.min(hi, p.length - 2);
        if (lo > hi) {
            return 0;
        }
        return ((p[hi + 1] - p[lo]) % MOD + MOD) % MOD;
    }
}
