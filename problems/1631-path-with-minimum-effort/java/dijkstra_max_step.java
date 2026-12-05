class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        int[][] effort = new int[m][n]; // the smallest "largest step" of any path found to each cell
        for (int[] row : effort) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        effort[0][0] = 0;
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // {effort, row, col}
        heap.add(new int[] {0, 0, 0});
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!heap.isEmpty()) {
            int[] top = heap.poll();
            int e = top[0];
            int r = top[1];
            int c = top[2];
            if (e > effort[r][c]) {
                continue; // an old, worse entry
            }
            if (r == m - 1 && c == n - 1) {
                return e; // final: every other path is at least this hard
            }
            for (int[] d : dirs) {
                int y = r + d[0];
                int x = c + d[1];
                if (y < 0 || y >= m || x < 0 || x >= n) {
                    continue;
                }
                int next = Math.max(e, Math.abs(heights[y][x] - heights[r][c])); // the path's largest step
                if (next < effort[y][x]) {
                    effort[y][x] = next;
                    heap.add(new int[] {next, y, x});
                }
            }
        }
        return 0;
    }
}
