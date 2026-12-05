class Solution {
    public int minimumMoves(int[][] grid) {
        int n = grid.length;
        // state: the tail cell (r, c) and the orientation: 0 = horizontal (head at c + 1), 1 = vertical (head at r + 1)
        int[][][] dist = new int[n][n][2];
        for (int[][] plane : dist) {
            for (int[] row : plane) {
                Arrays.fill(row, -1);
            }
        }
        Deque<int[]> queue = new ArrayDeque<>();
        dist[0][0][0] = 0;
        queue.add(new int[] {0, 0, 0});
        while (!queue.isEmpty()) {
            int[] s = queue.poll();
            int r = s[0];
            int c = s[1];
            int o = s[2];
            int d = dist[r][c][o];
            if (r == n - 1 && c == n - 2 && o == 0) {
                return d;
            }
            if (o == 0) {
                if (c + 2 < n && grid[r][c + 2] == 0) {
                    push(queue, dist, r, c + 1, 0, d); // slide right
                }
                if (r + 1 < n && grid[r + 1][c] == 0 && grid[r + 1][c + 1] == 0) {
                    push(queue, dist, r + 1, c, 0, d); // move down
                    push(queue, dist, r, c, 1, d); // rotate clockwise around the tail
                }
            } else {
                if (r + 2 < n && grid[r + 2][c] == 0) {
                    push(queue, dist, r + 1, c, 1, d); // slide down
                }
                if (c + 1 < n && grid[r][c + 1] == 0 && grid[r + 1][c + 1] == 0) {
                    push(queue, dist, r, c + 1, 1, d); // move right
                    push(queue, dist, r, c, 0, d); // rotate counter-clockwise around the tail
                }
            }
        }
        return -1;
    }

    private void push(Deque<int[]> queue, int[][][] dist, int r, int c, int o, int d) {
        if (dist[r][c][o] < 0) {
            dist[r][c][o] = d + 1;
            queue.add(new int[] {r, c, o});
        }
    }
}
