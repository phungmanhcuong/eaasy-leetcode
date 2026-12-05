class Solution {
    private static final int[] DR = {1, -1, 0, 0};
    private static final int[] DC = {0, 0, 1, -1};
    private int[][] matrix;
    private int[][] memo; // memo[r][c]: longest increasing path that starts at (r, c); 0 = not computed

    public int longestIncreasingPath(int[][] matrix) {
        this.matrix = matrix;
        int m = matrix.length;
        int n = matrix[0].length;
        memo = new int[m][n];
        int best = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                best = Math.max(best, longest(r, c));
            }
        }
        return best;
    }

    private int longest(int r, int c) {
        if (memo[r][c] != 0) {
            return memo[r][c];
        }
        int best = 1; // the cell alone
        for (int d = 0; d < 4; d++) {
            int nr = r + DR[d];
            int nc = c + DC[d];
            if (nr >= 0 && nr < matrix.length && nc >= 0 && nc < matrix[0].length
                    && matrix[nr][nc] > matrix[r][c]) {
                best = Math.max(best, 1 + longest(nr, nc)); // step to a strictly larger neighbour
            }
        }
        memo[r][c] = best;
        return best;
    }
}
