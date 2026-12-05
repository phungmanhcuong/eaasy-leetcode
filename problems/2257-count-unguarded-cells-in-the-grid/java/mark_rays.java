class Solution {
    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        int[][] cell = new int[m][n]; // 0 free, 1 seen, 2 guard, 3 wall
        for (int[] g : guards) {
            cell[g[0]][g[1]] = 2;
        }
        for (int[] w : walls) {
            cell[w[0]][w[1]] = 3;
        }
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] g : guards) {
            for (int[] s : steps) {
                int r = g[0] + s[0];
                int c = g[1] + s[1];
                while (r >= 0 && r < m && c >= 0 && c < n && cell[r][c] < 2) { // guards and walls block the view
                    cell[r][c] = 1;
                    r += s[0];
                    c += s[1];
                }
            }
        }
        int free = 0;
        for (int[] row : cell) {
            for (int v : row) {
                if (v == 0) {
                    free++;
                }
            }
        }
        return free;
    }
}
