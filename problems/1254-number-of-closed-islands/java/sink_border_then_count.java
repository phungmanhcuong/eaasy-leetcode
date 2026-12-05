class Solution {
    private int[][] grid;

    public int closedIsland(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        this.grid = new int[rows][];
        for (int r = 0; r < rows; r++) {
            this.grid[r] = grid[r].clone();
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if ((r == 0 || c == 0 || r == rows - 1 || c == cols - 1) && this.grid[r][c] == 0) {
                    sink(r, c); // land touching the border can never be closed
                }
            }
        }
        int islands = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (this.grid[r][c] == 0) {
                    islands++; // every land region left is surrounded by water
                    sink(r, c);
                }
            }
        }
        return islands;
    }

    /** Turn the whole land region containing (r, c) into water. */
    private void sink(int r, int c) {
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[] {r, c});
        grid[r][c] = 1;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!stack.isEmpty()) {
            int[] cell = stack.pop();
            for (int[] d : dirs) {
                int nr = cell[0] + d[0];
                int nc = cell[1] + d[1];
                if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length && grid[nr][nc] == 0) {
                    grid[nr][nc] = 1;
                    stack.push(new int[] {nr, nc});
                }
            }
        }
    }
}
