class Solution {
    public int minDistance(int[] houses, int k) {
        int n = houses.length;
        int[] h = houses.clone();
        Arrays.sort(h);
        int[][] cost = new int[n][n]; // cost[i][j]: one mailbox (at the median) for houses i..j
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                cost[i][j] = cost[i + 1][j - 1] + h[j] - h[i]; // the outer pair adds its full spread
            }
        }
        final int none = Integer.MAX_VALUE / 2;
        int[][] best = new int[k + 1][n + 1]; // best[m][i]: first i houses served by m mailboxes
        for (int[] row : best) {
            Arrays.fill(row, none);
        }
        best[0][0] = 0;
        for (int m = 1; m <= k; m++) {
            for (int i = 1; i <= n; i++) {
                for (int start = m - 1; start < i; start++) { // the last mailbox serves houses start..i-1
                    if (best[m - 1][start] < none) {
                        best[m][i] = Math.min(best[m][i], best[m - 1][start] + cost[start][i - 1]);
                    }
                }
            }
        }
        return best[k][n];
    }
}
