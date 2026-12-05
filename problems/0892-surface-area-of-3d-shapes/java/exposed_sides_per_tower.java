class Solution {
    public int surfaceArea(int[][] grid) {
        int n = grid.length;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int area = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int h = grid[r][c];
                if (h == 0) {
                    continue;
                }
                area += 2; // top and bottom
                for (int[] d : dirs) {
                    int nr = r + d[0];
                    int nc = c + d[1];
                    int neighbour = nr >= 0 && nr < n && nc >= 0 && nc < n ? grid[nr][nc] : 0;
                    area += Math.max(0, h - neighbour); // the part of this side above the neighbouring tower
                }
            }
        }
        return area;
    }
}
