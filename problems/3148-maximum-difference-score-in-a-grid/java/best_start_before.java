class Solution {
    public int maxScore(List<List<Integer>> grid) {
        int m = grid.size();
        int n = grid.get(0).size();
        int[][] low = new int[m][n]; // smallest value in the block from (0, 0) to (i, j)
        int best = Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int v = grid.get(i).get(j);
                int before = Integer.MAX_VALUE; // smallest possible start for this end
                if (i > 0) {
                    before = Math.min(before, low[i - 1][j]);
                }
                if (j > 0) {
                    before = Math.min(before, low[i][j - 1]);
                }
                if (before != Integer.MAX_VALUE) {
                    best = Math.max(best, v - before);
                }
                low[i][j] = Math.min(v, before);
            }
        }
        return best;
    }
}
