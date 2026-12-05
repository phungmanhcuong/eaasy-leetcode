class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        Deque<int[]> pacificStart = new ArrayDeque<>();
        Deque<int[]> atlanticStart = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            pacificStart.add(new int[] {r, 0});
            atlanticStart.add(new int[] {r, n - 1});
        }
        for (int c = 0; c < n; c++) {
            pacificStart.add(new int[] {0, c});
            atlanticStart.add(new int[] {m - 1, c});
        }
        boolean[][] pacific = flood(heights, pacificStart);
        boolean[][] atlantic = flood(heights, atlanticStart);
        List<List<Integer>> res = new ArrayList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    res.add(List.of(r, c));
                }
            }
        }
        return res;
    }

    /** Multi-source search uphill from the given border cells. */
    private boolean[][] flood(int[][] heights, Deque<int[]> queue) {
        int m = heights.length;
        int n = heights[0].length;
        boolean[][] reached = new boolean[m][n];
        for (int[] cell : queue) {
            reached[cell[0]][cell[1]] = true;
        }
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int d = 0; d < 4; d++) {
                int r = cell[0] + dr[d];
                int c = cell[1] + dc[d];
                if (r >= 0 && r < m && c >= 0 && c < n && !reached[r][c]
                        && heights[r][c] >= heights[cell[0]][cell[1]]) {
                    reached[r][c] = true;
                    queue.add(new int[] {r, c});
                }
            }
        }
        return reached;
    }
}
