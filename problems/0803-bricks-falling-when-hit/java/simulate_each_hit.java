class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int[] hitBricks(int[][] grid, int[][] hits) {
        int[][] g = new int[grid.length][];
        for (int r = 0; r < grid.length; r++) {
            g[r] = grid[r].clone();
        }
        dropLoose(g); // bricks that are loose from the start fall before any hit; they are not counted
        int[] res = new int[hits.length];
        for (int i = 0; i < hits.length; i++) {
            if (g[hits[i][0]][hits[i][1]] == 0) {
                continue;
            }
            g[hits[i][0]][hits[i][1]] = 0;
            res[i] = dropLoose(g);
        }
        return res;
    }

    /** Removes every brick not connected to the top row and returns how many fell. */
    private int dropLoose(int[][] g) {
        int m = g.length;
        int n = g[0].length;
        boolean[][] stable = new boolean[m][n]; // reachable from the top row
        Deque<int[]> stack = new ArrayDeque<>();
        for (int c = 0; c < n; c++) {
            if (g[0][c] == 1) {
                stable[0][c] = true;
                stack.push(new int[] {0, c});
            }
        }
        while (!stack.isEmpty()) {
            int[] cur = stack.pop();
            for (int[] d : DIRS) {
                int r = cur[0] + d[0];
                int c = cur[1] + d[1];
                if (r >= 0 && r < m && c >= 0 && c < n && g[r][c] == 1 && !stable[r][c]) {
                    stable[r][c] = true;
                    stack.push(new int[] {r, c});
                }
            }
        }
        int fallen = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (g[r][c] == 1 && !stable[r][c]) {
                    g[r][c] = 0; // it falls and disappears
                    fallen++;
                }
            }
        }
        return fallen;
    }
}
