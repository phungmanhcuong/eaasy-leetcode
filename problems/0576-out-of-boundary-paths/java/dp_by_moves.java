class Solution {
    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        final int mod = 1_000_000_007;
        int[][] ways = new int[m][n]; // ways[r][c]: paths of the current length that are at (r, c), still inside
        ways[startRow][startColumn] = 1;
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        long out = 0;
        for (int move = 0; move < maxMove; move++) {
            int[][] next = new int[m][n];
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    int w = ways[r][c];
                    if (w == 0) {
                        continue;
                    }
                    for (int d = 0; d < 4; d++) {
                        int nr = r + dr[d];
                        int nc = c + dc[d];
                        if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                            out += w; // this step leaves the grid: the path is complete
                        } else {
                            next[nr][nc] = (next[nr][nc] + w) % mod;
                        }
                    }
                }
            }
            out %= mod;
            ways = next;
        }
        return (int) out;
    }
}
