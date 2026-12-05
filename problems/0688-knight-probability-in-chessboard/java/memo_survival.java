class Solution {
    private static final int[][] MOVES = {{1, 2}, {2, 1}, {-1, 2}, {-2, 1}, {1, -2}, {2, -1}, {-1, -2}, {-2, -1}};
    private int n;
    private Double[][][] memo;

    public double knightProbability(int n, int k, int row, int column) {
        this.n = n;
        memo = new Double[k + 1][n][n];
        return survive(k, row, column);
    }

    /** Probability of still being on the board after `left` more moves from (r, c). */
    private double survive(int left, int r, int c) {
        if (r < 0 || r >= n || c < 0 || c >= n) {
            return 0; // already off the board
        }
        if (left == 0) {
            return 1;
        }
        if (memo[left][r][c] != null) {
            return memo[left][r][c];
        }
        double total = 0;
        for (int[] m : MOVES) {
            total += survive(left - 1, r + m[0], c + m[1]);
        }
        memo[left][r][c] = total / 8;
        return total / 8;
    }
}
