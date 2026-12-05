class Solution {
    // directions: 0 up, 1 right, 2 down, 3 left
    private static final int[][] OPEN = {
        {}, {1, 3}, {0, 2}, {3, 2}, {1, 2}, {3, 0}, {1, 0}
    }; // which sides each street piece 1..6 opens to
    private static final int[] DR = {-1, 0, 1, 0};
    private static final int[] DC = {0, 1, 0, -1};

    public boolean hasValidPath(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0});
        seen[0][0] = true;
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];
            if (r == m - 1 && c == n - 1) {
                return true;
            }
            for (int dir : OPEN[grid[r][c]]) {
                int nr = r + DR[dir];
                int nc = c + DC[dir];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n || seen[nr][nc]) {
                    continue;
                }
                int back = (dir + 2) % 4; // the neighbour must open back toward us
                for (int d : OPEN[grid[nr][nc]]) {
                    if (d == back) {
                        seen[nr][nc] = true;
                        queue.add(new int[] {nr, nc});
                        break;
                    }
                }
            }
        }
        return false;
    }
}
