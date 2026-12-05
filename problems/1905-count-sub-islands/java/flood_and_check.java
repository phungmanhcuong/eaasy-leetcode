class Solution {
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int m = grid2.length;
        int n = grid2[0].length;
        int count = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid2[r][c] != 1) {
                    continue;
                }
                boolean inside = true; // every cell so far is land in grid1 too
                Deque<int[]> stack = new ArrayDeque<>();
                stack.push(new int[] {r, c});
                grid2[r][c] = 0; // mark as visited
                while (!stack.isEmpty()) {
                    int[] cell = stack.pop();
                    if (grid1[cell[0]][cell[1]] == 0) {
                        inside = false; // keep going anyway, to mark the whole island
                    }
                    for (int[] d : dirs) {
                        int y = cell[0] + d[0];
                        int x = cell[1] + d[1];
                        if (y >= 0 && y < m && x >= 0 && x < n && grid2[y][x] == 1) {
                            grid2[y][x] = 0;
                            stack.push(new int[] {y, x});
                        }
                    }
                }
                if (inside) {
                    count++;
                }
            }
        }
        return count;
    }
}
