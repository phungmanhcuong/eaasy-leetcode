class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] seen = new boolean[n][n];
        // {height, row, column}: the lowest cell on the frontier first
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        heap.add(new int[] {grid[0][0], 0, 0});
        seen[0][0] = true;
        int time = 0; // the highest cell entered so far
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            time = Math.max(time, cur[0]);
            if (cur[1] == n - 1 && cur[2] == n - 1) {
                return time;
            }
            for (int[] d : dirs) {
                int r = cur[1] + d[0];
                int c = cur[2] + d[1];
                if (r >= 0 && r < n && c >= 0 && c < n && !seen[r][c]) {
                    seen[r][c] = true;
                    heap.add(new int[] {grid[r][c], r, c});
                }
            }
        }
        return -1;
    }
}
