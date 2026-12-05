class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int lo = 1;
        int hi = 1;
        for (int[] row : dungeon) {
            for (int x : row) {
                if (x < 0) {
                    hi += -x; // surviving every demon in the grid is certainly enough
                }
            }
        }
        while (lo < hi) { // smallest starting health that works
            int mid = (lo + hi) >>> 1;
            if (survives(dungeon, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Can the knight reach the princess when starting with `start` points? */
    private boolean survives(int[][] dungeon, int start) {
        int n = dungeon[0].length;
        // best[c]: largest health possible on leaving cell (r, c); 0 means "cannot be reached alive"
        long[] best = new long[n + 1];
        for (int r = 0; r < dungeon.length; r++) {
            for (int c = 0; c < n; c++) {
                long from = r == 0 && c == 0 ? start : Math.max(best[c + 1], c > 0 ? best[c] : 0);
                best[c + 1] = from > 0 ? Math.max(0, from + dungeon[r][c]) : 0;
            }
        }
        return best[n] > 0;
    }
}
