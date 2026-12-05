class Solution {
    public int minimumTime(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if (grid[0][1] > 1 && grid[1][0] > 1) {
            return -1; // stuck at the start: no cell to step back and forth with
        }
        int[][] dist = new int[m][n];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]); // {time, row, col}
        pq.add(new int[] {0, 0, 0});
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int t = cur[0];
            if (t > dist[cur[1]][cur[2]]) {
                continue;
            }
            if (cur[1] == m - 1 && cur[2] == n - 1) {
                return t;
            }
            for (int[] s : steps) {
                int r = cur[1] + s[0];
                int c = cur[2] + s[1];
                if (r < 0 || r >= m || c < 0 || c >= n) {
                    continue;
                }
                int arrive = t + 1;
                if (arrive < grid[r][c]) {
                    int wait = grid[r][c] - arrive; // spend it stepping back and forth, 2 seconds a round
                    arrive = grid[r][c] + (wait % 2); // an odd gap costs one extra second
                }
                if (arrive < dist[r][c]) {
                    dist[r][c] = arrive;
                    pq.add(new int[] {arrive, r, c});
                }
            }
        }
        return -1;
    }
}
