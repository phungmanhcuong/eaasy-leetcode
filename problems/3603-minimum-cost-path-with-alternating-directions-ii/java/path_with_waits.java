class Solution {
    public long minCost(int m, int n, int[][] waitCost) {
        long[] best = new long[n]; // best[j]: cheapest way to stand on (i, j) and finish its wait
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                long enter = (long) (i + 1) * (j + 1);
                long before;
                if (i == 0 && j == 0) {
                    before = 0; // the start: we are already there
                } else if (i == 0) {
                    before = best[j - 1];
                } else if (j == 0) {
                    before = best[j];
                } else {
                    before = Math.min(best[j], best[j - 1]);
                }
                boolean last = i == m - 1 && j == n - 1;
                boolean first = i == 0 && j == 0;
                best[j] = before + enter + (first || last ? 0 : waitCost[i][j]); // wait on every middle cell
            }
        }
        return best[n - 1];
    }
}
