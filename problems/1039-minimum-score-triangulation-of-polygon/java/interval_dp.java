class Solution {
    public int minScoreTriangulation(int[] values) {
        int n = values.length;
        // cost[i][j]: cheapest triangulation of the polygon formed by the vertices i, i+1, ..., j
        int[][] cost = new int[n][n];
        for (int gap = 2; gap < n; gap++) {
            for (int i = 0; i + gap < n; i++) {
                int j = i + gap;
                int best = Integer.MAX_VALUE;
                for (int k = i + 1; k < j; k++) { // the triangle that sits on the edge (i, j)
                    best = Math.min(best, cost[i][k] + cost[k][j] + values[i] * values[k] * values[j]);
                }
                cost[i][j] = best;
            }
        }
        return cost[0][n - 1];
    }
}
