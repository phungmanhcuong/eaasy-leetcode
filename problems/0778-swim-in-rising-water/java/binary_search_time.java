class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int lo = Math.max(grid[0][0], grid[n - 1][n - 1]); // both corners must be under water
        int hi = n * n - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (reachable(grid, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Can the far corner be reached using only cells of height <= t? */
    private boolean reachable(int[][] grid, int t) {
        int n = grid.length;
        boolean[][] seen = new boolean[n][n];
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[] {0, 0});
        seen[0][0] = true;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!stack.isEmpty()) {
            int[] cur = stack.pop();
            if (cur[0] == n - 1 && cur[1] == n - 1) {
                return true;
            }
            for (int[] d : dirs) {
                int r = cur[0] + d[0];
                int c = cur[1] + d[1];
                if (r >= 0 && r < n && c >= 0 && c < n && !seen[r][c] && grid[r][c] <= t) {
                    seen[r][c] = true;
                    stack.push(new int[] {r, c});
                }
            }
        }
        return false;
    }
}
