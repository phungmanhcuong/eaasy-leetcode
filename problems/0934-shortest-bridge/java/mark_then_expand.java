class Solution {
    public int shortestBridge(int[][] grid) {
        int n = grid.length;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        boolean[][] seen = new boolean[n][n];
        Deque<int[]> queue = new ArrayDeque<>(); // every cell of the first island: the BFS sources
        // 1. find one land cell and flood-fill its island
        outer:
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    Deque<int[]> stack = new ArrayDeque<>();
                    stack.push(new int[] {r, c});
                    seen[r][c] = true;
                    while (!stack.isEmpty()) {
                        int[] cell = stack.pop();
                        queue.add(cell);
                        for (int[] d : dirs) {
                            int nr = cell[0] + d[0];
                            int nc = cell[1] + d[1];
                            if (nr >= 0 && nr < n && nc >= 0 && nc < n && !seen[nr][nc] && grid[nr][nc] == 1) {
                                seen[nr][nc] = true;
                                stack.push(new int[] {nr, nc});
                            }
                        }
                    }
                    break outer;
                }
            }
        }
        // 2. grow the island one ring of water at a time
        int flips = 0;
        while (!queue.isEmpty()) {
            for (int k = queue.size(); k > 0; k--) {
                int[] cell = queue.poll();
                for (int[] d : dirs) {
                    int nr = cell[0] + d[0];
                    int nc = cell[1] + d[1];
                    if (nr < 0 || nr >= n || nc < 0 || nc >= n || seen[nr][nc]) {
                        continue;
                    }
                    if (grid[nr][nc] == 1) {
                        return flips; // unseen land belongs to the other island
                    }
                    seen[nr][nc] = true;
                    queue.add(new int[] {nr, nc});
                }
            }
            flips++;
        }
        return -1; // not reached: there are exactly two islands
    }
}
