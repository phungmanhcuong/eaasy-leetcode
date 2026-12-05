class Solution {
    public int numberOfSubmatrices(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] xs = new int[m + 1][n + 1]; // X count in the top-left i x j block
        int[][] ys = new int[m + 1][n + 1];
        int count = 0;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char c = grid[i - 1][j - 1];
                xs[i][j] = (c == 'X' ? 1 : 0) + xs[i - 1][j] + xs[i][j - 1] - xs[i - 1][j - 1];
                ys[i][j] = (c == 'Y' ? 1 : 0) + ys[i - 1][j] + ys[i][j - 1] - ys[i - 1][j - 1];
                if (xs[i][j] == ys[i][j] && xs[i][j] > 0) {
                    count++;
                }
            }
        }
        return count;
    }
}
