class Solution {
    public int findMaxFish(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        int best = 0;
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0 || seen[r][c]) {
                    continue;
                }
                int fish = 0;
                Deque<int[]> stack = new ArrayDeque<>();
                stack.push(new int[] {r, c});
                seen[r][c] = true;
                while (!stack.isEmpty()) { // the whole group of water cells
                    int[] cur = stack.pop();
                    fish += grid[cur[0]][cur[1]];
                    for (int[] s : steps) {
                        int a = cur[0] + s[0];
                        int b = cur[1] + s[1];
                        if (a >= 0 && a < m && b >= 0 && b < n && grid[a][b] > 0 && !seen[a][b]) {
                            seen[a][b] = true;
                            stack.push(new int[] {a, b});
                        }
                    }
                }
                best = Math.max(best, fish);
            }
        }
        return best;
    }
}
