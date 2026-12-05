class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        int best = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1 && !seen[r][c]) {
                    best = Math.max(best, area(grid, seen, r, c));
                }
            }
        }
        return best;
    }

    /** Number of land cells reachable from (r, c), marking them as seen. */
    private int area(int[][] grid, boolean[][] seen, int r, int c) {
        int count = 0;
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[] {r, c});
        seen[r][c] = true; // mark when pushing: no cell enters the stack twice
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!stack.isEmpty()) {
            int[] cur = stack.pop();
            count++;
            for (int[] d : dirs) {
                int nr = cur[0] + d[0];
                int nc = cur[1] + d[1];
                if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length
                        && grid[nr][nc] == 1 && !seen[nr][nc]) {
                    seen[nr][nc] = true;
                    stack.push(new int[] {nr, nc});
                }
            }
        }
        return count;
    }
}
