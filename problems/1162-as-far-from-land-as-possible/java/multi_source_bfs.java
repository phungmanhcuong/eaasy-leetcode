class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        int[][] dist = new int[n][n];
        Deque<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    queue.add(new int[] {r, c}); // every land cell is a source at distance 0
                } else {
                    dist[r][c] = -1; // water, not reached yet
                }
            }
        }
        if (queue.isEmpty() || queue.size() == n * n) {
            return -1; // no land, or no water
        }
        int farthest = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] d : dirs) {
                int nr = cell[0] + d[0];
                int nc = cell[1] + d[1];
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && dist[nr][nc] < 0) {
                    dist[nr][nc] = dist[cell[0]][cell[1]] + 1;
                    farthest = dist[nr][nc]; // BFS reaches cells in order of distance: the last is the largest
                    queue.add(new int[] {nr, nc});
                }
            }
        }
        return farthest;
    }
}
