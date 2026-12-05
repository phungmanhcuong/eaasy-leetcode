class Solution {
    public int minCost(int n, int[] cuts) {
        int m = cuts.length;
        int[] p = new int[m + 2]; // the stick's two ends and every cut point, sorted
        p[0] = 0;
        p[m + 1] = n;
        int[] sorted = cuts.clone();
        Arrays.sort(sorted);
        System.arraycopy(sorted, 0, p, 1, m);
        int[][] best = new int[m + 2][m + 2]; // best[i][j]: make every cut strictly between p[i] and p[j]
        for (int gap = 2; gap <= m + 1; gap++) { // shorter pieces first
            for (int i = 0; i + gap <= m + 1; i++) {
                int j = i + gap;
                int cheapest = Integer.MAX_VALUE;
                for (int k = i + 1; k < j; k++) { // cut at p[k] first
                    cheapest = Math.min(cheapest, best[i][k] + best[k][j]);
                }
                best[i][j] = cheapest + p[j] - p[i]; // that first cut costs the piece's length
            }
        }
        return best[0][m + 1];
    }
}
