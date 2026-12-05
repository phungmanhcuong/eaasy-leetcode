class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) {
            return -1;
        }
        int[][] dist = new int[n][n]; // number of cells on the shortest path; 0 = not reached
        dist[0][0] = 1;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0});
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];
            if (r == n - 1 && c == n - 1) {
                return dist[r][c];
            }
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = r + dr;
                    int nc = c + dc;
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0 && dist[nr][nc] == 0) {
                        dist[nr][nc] = dist[r][c] + 1; // marked when enqueued: each cell enters the queue once
                        queue.add(new int[] {nr, nc});
                    }
                }
            }
        }
        return -1;
    }
}
