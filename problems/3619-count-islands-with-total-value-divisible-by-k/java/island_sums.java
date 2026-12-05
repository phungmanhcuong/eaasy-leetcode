class Solution {
    public int countIslands(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0 || seen[i][j]) {
                    continue;
                }
                long sum = 0;
                Deque<int[]> stack = new ArrayDeque<>();
                stack.push(new int[] {i, j});
                seen[i][j] = true;
                while (!stack.isEmpty()) { // flood-fill one island
                    int[] c = stack.pop();
                    sum += grid[c[0]][c[1]];
                    for (int[] d : dirs) {
                        int a = c[0] + d[0];
                        int b = c[1] + d[1];
                        if (a >= 0 && a < m && b >= 0 && b < n && grid[a][b] > 0 && !seen[a][b]) {
                            seen[a][b] = true;
                            stack.push(new int[] {a, b});
                        }
                    }
                }
                if (sum % k == 0) {
                    count++;
                }
            }
        }
        return count;
    }
}
