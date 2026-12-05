class Solution {
    public int regionsBySlashes(String[] grid) {
        int n = grid.length;
        int size = 3 * n;
        boolean[][] wall = new boolean[size][size];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                char ch = grid[r].charAt(c);
                for (int k = 0; k < 3; k++) {
                    if (ch == '/') {
                        wall[3 * r + k][3 * c + 2 - k] = true; // anti-diagonal of the 3 x 3 block
                    } else if (ch == '\\') {
                        wall[3 * r + k][3 * c + k] = true; // main diagonal
                    }
                }
            }
        }
        int regions = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (wall[r][c]) {
                    continue;
                }
                regions++;
                Deque<int[]> stack = new ArrayDeque<>();
                stack.push(new int[] {r, c});
                wall[r][c] = true; // visited pixels are turned into walls
                while (!stack.isEmpty()) {
                    int[] cell = stack.pop();
                    for (int[] d : dirs) {
                        int nr = cell[0] + d[0];
                        int nc = cell[1] + d[1];
                        if (nr >= 0 && nr < size && nc >= 0 && nc < size && !wall[nr][nc]) {
                            wall[nr][nc] = true;
                            stack.push(new int[] {nr, nc});
                        }
                    }
                }
            }
        }
        return regions;
    }
}
