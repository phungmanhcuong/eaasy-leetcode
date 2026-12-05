class Solution {
    private int[][] heights;
    private int m;
    private int n;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        this.heights = heights;
        m = heights.length;
        n = heights[0].length;
        boolean[][] pacific = new boolean[m][n]; // cells from which water can reach the Pacific
        boolean[][] atlantic = new boolean[m][n];
        for (int r = 0; r < m; r++) {
            climb(r, 0, pacific); // left edge
            climb(r, n - 1, atlantic); // right edge
        }
        for (int c = 0; c < n; c++) {
            climb(0, c, pacific); // top edge
            climb(m - 1, c, atlantic); // bottom edge
        }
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

    /** Marks every cell from which water can flow down to (r, c): walk to neighbours of equal or greater height. */
    private void climb(int r, int c, boolean[][] reached) {
        if (reached[r][c]) {
            return;
        }
        reached[r][c] = true;
        int h = heights[r][c];
        if (r > 0 && heights[r - 1][c] >= h) {
            climb(r - 1, c, reached);
        }
        if (r + 1 < m && heights[r + 1][c] >= h) {
            climb(r + 1, c, reached);
        }
        if (c > 0 && heights[r][c - 1] >= h) {
            climb(r, c - 1, reached);
        }
        if (c + 1 < n && heights[r][c + 1] >= h) {
            climb(r, c + 1, reached);
        }
    }
}
