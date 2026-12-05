class Solution {
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        int best = 0;
        boolean anyWater = false;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    anyWater = true;
                    grid[r][c] = 1;
                    best = Math.max(best, areaFrom(grid, r, c)); // the island that contains the flipped cell
                    grid[r][c] = 0;
                }
            }
        }
        return anyWater ? best : n * n;
    }

    private int areaFrom(int[][] grid, int sr, int sc) {
        int n = grid.length;
        boolean[][] seen = new boolean[n][n];
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[] {sr, sc});
        seen[sr][sc] = true;
        int count = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!stack.isEmpty()) {
            int[] cur = stack.pop();
            count++;
            for (int[] d : dirs) {
                int r = cur[0] + d[0];
                int c = cur[1] + d[1];
                if (r >= 0 && r < n && c >= 0 && c < n && grid[r][c] == 1 && !seen[r][c]) {
                    seen[r][c] = true;
                    stack.push(new int[] {r, c});
                }
            }
        }
        return count;
    }
}
