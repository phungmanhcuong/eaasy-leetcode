class Solution {
    public int[] hitBricks(int[][] grid, int[][] hits) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] g = new int[m][];
        for (int r = 0; r < m; r++) {
            g[r] = grid[r].clone();
        }
        int[] res = new int[hits.length];
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int i = 0; i < hits.length; i++) {
            if (g[hits[i][0]][hits[i][1]] == 0) {
                continue;
            }
            g[hits[i][0]][hits[i][1]] = 0;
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
                for (int[] d : dirs) {
                    int r = cur[0] + d[0];
                    int c = cur[1] + d[1];
                    if (r >= 0 && r < m && c >= 0 && c < n && g[r][c] == 1 && !stable[r][c]) {
                        stable[r][c] = true;
                        stack.push(new int[] {r, c});
                    }
                }
            }
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    if (g[r][c] == 1 && !stable[r][c]) {
                        g[r][c] = 0; // it falls and disappears
                        res[i]++;
                    }
                }
            }
        }
        return res;
    }
}
