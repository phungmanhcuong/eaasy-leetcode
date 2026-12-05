class Solution {
    public int shortestPath(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        if (k >= m + n - 2) {
            return m + n - 2; // enough budget to walk straight through anything
        }
        int[][] bestLeft = new int[m][n]; // most eliminations left when reaching each cell; -1 = not reached
        for (int[] row : bestLeft) {
            Arrays.fill(row, -1);
        }
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0, k});
        bestLeft[0][0] = k;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int steps = 0; !queue.isEmpty(); steps++) {
            for (int size = queue.size(); size > 0; size--) {
                int[] s = queue.poll();
                if (s[0] == m - 1 && s[1] == n - 1) {
                    return steps;
                }
                for (int[] d : dirs) {
                    int r = s[0] + d[0];
                    int c = s[1] + d[1];
                    if (r < 0 || r >= m || c < 0 || c >= n) {
                        continue;
                    }
                    int left = s[2] - grid[r][c]; // stepping on an obstacle uses one elimination
                    if (left > bestLeft[r][c]) { // only worth it with more budget than before
                        bestLeft[r][c] = left;
                        queue.add(new int[] {r, c, left});
                    }
                }
            }
        }
        return -1;
    }
}
