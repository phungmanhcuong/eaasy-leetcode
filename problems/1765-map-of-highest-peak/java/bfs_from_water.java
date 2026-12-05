class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int m = isWater.length;
        int n = isWater[0].length;
        int[][] height = new int[m][n];
        Deque<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                height[r][c] = -1;
                if (isWater[r][c] == 1) {
                    height[r][c] = 0; // all water cells start the search together
                    queue.add(new int[] {r, c});
                }
            }
        }
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] d : dirs) {
                int y = cell[0] + d[0];
                int x = cell[1] + d[1];
                if (y >= 0 && y < m && x >= 0 && x < n && height[y][x] == -1) {
                    height[y][x] = height[cell[0]][cell[1]] + 1; // one step further from water
                    queue.add(new int[] {y, x});
                }
            }
        }
        return height;
    }
}
