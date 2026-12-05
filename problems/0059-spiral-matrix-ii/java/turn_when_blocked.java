class Solution {
    public int[][] generateMatrix(int n) {
        int[][] res = new int[n][n]; // 0 means "not filled yet"
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}}; // right, down, left, up
        int r = 0;
        int c = 0;
        int d = 0;
        for (int value = 1; value <= n * n; value++) {
            res[r][c] = value;
            int nr = r + dirs[d][0];
            int nc = c + dirs[d][1];
            if (nr < 0 || nr >= n || nc < 0 || nc >= n || res[nr][nc] != 0) {
                d = (d + 1) % 4; // a wall or a filled cell ahead: turn right
                nr = r + dirs[d][0];
                nc = c + dirs[d][1];
            }
            r = nr;
            c = nc;
        }
        return res;
    }
}
