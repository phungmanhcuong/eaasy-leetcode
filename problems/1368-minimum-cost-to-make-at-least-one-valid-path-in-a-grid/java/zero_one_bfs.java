class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}}; // signs 1..4: right, left, down, up
        int[][] cost = new int[m][n];
        for (int[] row : cost) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        cost[0][0] = 0;
        Deque<int[]> deque = new ArrayDeque<>();
        deque.add(new int[] {0, 0});
        while (!deque.isEmpty()) {
            int[] cell = deque.pollFirst();
            int r = cell[0];
            int c = cell[1];
            for (int k = 0; k < 4; k++) {
                int nr = r + dirs[k][0];
                int nc = c + dirs[k][1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }
                int step = grid[r][c] == k + 1 ? 0 : 1; // following the arrow is free
                if (cost[r][c] + step < cost[nr][nc]) {
                    cost[nr][nc] = cost[r][c] + step;
                    if (step == 0) {
                        deque.addFirst(new int[] {nr, nc}); // free moves are handled first
                    } else {
                        deque.addLast(new int[] {nr, nc});
                    }
                }
            }
        }
        return cost[m - 1][n - 1];
    }
}
