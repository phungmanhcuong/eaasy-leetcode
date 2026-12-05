class Solution {
    private int[][] memo;
    private int[] values;

    public int minScoreTriangulation(int[] values) {
        this.values = values;
        int n = values.length;
        memo = new int[n][n];
        return solve(0, n - 1);
    }

    private int solve(int i, int j) {
        if (j - i < 2) {
            return 0; // an edge: nothing to triangulate
        }
        if (memo[i][j] != 0) {
            return memo[i][j];
        }
        int best = Integer.MAX_VALUE;
        for (int k = i + 1; k < j; k++) {
            best = Math.min(best, solve(i, k) + solve(k, j) + values[i] * values[k] * values[j]);
        }
        memo[i][j] = best;
        return best;
    }
}
