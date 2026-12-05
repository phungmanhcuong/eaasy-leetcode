class Solution {
    public int latestDayToCross(int row, int col, int[][] cells) {
        int lo = 0;
        int hi = cells.length; // the last day on which crossing still works
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            if (canCross(row, col, cells, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    private boolean canCross(int row, int col, int[][] cells, int day) {
        boolean[][] water = new boolean[row][col];
        for (int i = 0; i < day; i++) {
            water[cells[i][0] - 1][cells[i][1] - 1] = true; // flooded by the end of `day`
        }
        boolean[][] seen = new boolean[row][col];
        Deque<int[]> queue = new ArrayDeque<>();
        for (int c = 0; c < col; c++) {
            if (!water[0][c]) {
                seen[0][c] = true;
                queue.add(new int[] {0, c}); // start anywhere on the top row
            }
        }
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            if (cell[0] == row - 1) {
                return true; // reached the bottom row
            }
            for (int[] d : dirs) {
                int y = cell[0] + d[0];
                int x = cell[1] + d[1];
                if (y >= 0 && y < row && x >= 0 && x < col && !water[y][x] && !seen[y][x]) {
                    seen[y][x] = true;
                    queue.add(new int[] {y, x});
                }
            }
        }
        return false;
    }
}
