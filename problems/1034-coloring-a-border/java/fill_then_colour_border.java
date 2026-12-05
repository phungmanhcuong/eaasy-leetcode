class Solution {
    public int[][] colorBorder(int[][] grid, int row, int col, int color) {
        int rows = grid.length;
        int cols = grid[0].length;
        int original = grid[row][col];
        boolean[][] inComponent = new boolean[rows][cols];
        List<int[]> border = new ArrayList<>();
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[] {row, col});
        inComponent[row][col] = true;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!stack.isEmpty()) {
            int[] cell = stack.pop();
            boolean onBorder = false;
            for (int[] d : dirs) {
                int nr = cell[0] + d[0];
                int nc = cell[1] + d[1];
                if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || grid[nr][nc] != original) {
                    onBorder = true; // the grid edge, or a neighbour of another colour
                } else if (!inComponent[nr][nc]) {
                    inComponent[nr][nc] = true;
                    stack.push(new int[] {nr, nc});
                }
            }
            if (onBorder) {
                border.add(cell);
            }
        }
        int[][] res = new int[rows][];
        for (int r = 0; r < rows; r++) {
            res[r] = grid[r].clone();
        }
        for (int[] cell : border) {
            res[cell[0]][cell[1]] = color; // recolour only after the whole component has been examined
        }
        return res;
    }
}
