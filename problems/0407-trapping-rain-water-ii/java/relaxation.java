class Solution {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length;
        int n = heightMap[0].length;
        int[][] level = new int[m][n]; // water surface at each cell
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                boolean border = r == 0 || r == m - 1 || c == 0 || c == n - 1;
                level[r][c] = border ? heightMap[r][c] : Integer.MAX_VALUE; // inner cells start "full to the top"
            }
        }
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        boolean changed = true;
        while (changed) { // lower the levels until nothing can drain any more
            changed = false;
            for (int r = 1; r < m - 1; r++) {
                for (int c = 1; c < n - 1; c++) {
                    int lowest = Integer.MAX_VALUE;
                    for (int d = 0; d < 4; d++) {
                        lowest = Math.min(lowest, level[r + dr[d]][c + dc[d]]);
                    }
                    int want = Math.max(heightMap[r][c], lowest); // water drains to the lowest neighbouring surface
                    if (want < level[r][c]) {
                        level[r][c] = want;
                        changed = true;
                    }
                }
            }
        }
        int water = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                water += level[r][c] - heightMap[r][c];
            }
        }
        return water;
    }
}
