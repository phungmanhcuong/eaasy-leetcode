class Solution {
    public int minDays(int[][] grid) {
        if (islands(grid) != 1) {
            return 0; // already not one island
        }
        int m = grid.length;
        int n = grid[0].length;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    grid[r][c] = 0; // try removing this cell
                    int count = islands(grid);
                    grid[r][c] = 1;
                    if (count != 1) {
                        return 1;
                    }
                }
            }
        }
        return 2; // two cells can always cut off a corner of the island
    }

    private int islands(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        int count = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0 || seen[r][c]) {
                    continue;
                }
                count++;
                Deque<int[]> stack = new ArrayDeque<>();
                stack.push(new int[] {r, c});
                seen[r][c] = true;
                while (!stack.isEmpty()) {
                    int[] cell = stack.pop();
                    for (int[] d : dirs) {
                        int y = cell[0] + d[0];
                        int x = cell[1] + d[1];
                        if (y >= 0 && y < m && x >= 0 && x < n && grid[y][x] == 1 && !seen[y][x]) {
                            seen[y][x] = true;
                            stack.push(new int[] {y, x});
                        }
                    }
                }
            }
        }
        return count;
    }
}
