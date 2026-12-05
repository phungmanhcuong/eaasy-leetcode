class Solution {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private int m;
    private int n;
    private int[][] grid;
    private int[][] fire; // the minute fire reaches each cell

    public int maximumMinutes(int[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;
        fire = new int[m][n];
        for (int[] row : fire) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        Deque<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    fire[r][c] = 0;
                    queue.add(new int[] {r, c});
                }
            }
        }
        while (!queue.isEmpty()) { // fire spreads one cell per minute
            int[] cur = queue.poll();
            for (int[] s : STEPS) {
                int r = cur[0] + s[0];
                int c = cur[1] + s[1];
                if (r >= 0 && r < m && c >= 0 && c < n && grid[r][c] != 2 && fire[r][c] == Integer.MAX_VALUE) {
                    fire[r][c] = fire[cur[0]][cur[1]] + 1;
                    queue.add(new int[] {r, c});
                }
            }
        }
        if (canEscape(1_000_000_000)) {
            return 1_000_000_000; // the fire never cuts the way
        }
        int lo = -1;
        int hi = m * n;
        while (lo < hi) { // the longest wait that still works
            int mid = lo + (hi - lo + 1) / 2;
            if (canEscape(mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    private boolean canEscape(int wait) {
        if (wait >= fire[0][0]) {
            return false;
        }
        int[][] seen = new int[m][n];
        seen[0][0] = 1;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0, wait});
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            for (int[] s : STEPS) {
                int r = cur[0] + s[0];
                int c = cur[1] + s[1];
                int t = cur[2] + 1; // the minute the person arrives
                if (r < 0 || r >= m || c < 0 || c >= n || grid[r][c] == 2 || seen[r][c] == 1) {
                    continue;
                }
                if (r == m - 1 && c == n - 1) {
                    if (t <= fire[r][c]) {
                        return true; // arriving together with the fire is allowed at the safehouse
                    }
                    continue;
                }
                if (t < fire[r][c]) { // elsewhere the person must be strictly earlier
                    seen[r][c] = 1;
                    queue.add(new int[] {r, c, t});
                }
            }
        }
        return false;
    }
}
