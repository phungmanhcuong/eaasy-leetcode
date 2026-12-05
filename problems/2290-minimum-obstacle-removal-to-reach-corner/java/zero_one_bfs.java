class Solution {
    public int minimumObstacles(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dist = new int[m][n];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = 0;
        Deque<int[]> deque = new ArrayDeque<>();
        deque.add(new int[] {0, 0});
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!deque.isEmpty()) {
            int[] cur = deque.pollFirst();
            for (int[] s : steps) {
                int r = cur[0] + s[0];
                int c = cur[1] + s[1];
                if (r < 0 || r >= m || c < 0 || c >= n) {
                    continue;
                }
                int d = dist[cur[0]][cur[1]] + grid[r][c]; // an obstacle costs 1 to remove
                if (d < dist[r][c]) {
                    dist[r][c] = d;
                    if (grid[r][c] == 0) {
                        deque.addFirst(new int[] {r, c}); // free move: handle it first
                    } else {
                        deque.addLast(new int[] {r, c});
                    }
                }
            }
        }
        return dist[m - 1][n - 1];
    }
}
