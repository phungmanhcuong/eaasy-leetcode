class Solution {
    public int maximumAmount(int[][] coins) {
        int m = coins.length;
        int n = coins[0].length;
        final int none = Integer.MIN_VALUE / 2;
        int[][][] best = new int[m][n][3]; // best[i][j][t]: most money at (i, j) with t neutralisations used
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                for (int t = 0; t < 3; t++) {
                    int before;
                    if (i == 0 && j == 0) {
                        before = t == 0 ? 0 : none; // start with nothing used
                    } else {
                        before = none;
                        if (i > 0) {
                            before = Math.max(before, best[i - 1][j][t]);
                        }
                        if (j > 0) {
                            before = Math.max(before, best[i][j - 1][t]);
                        }
                    }
                    int v = before == none ? none : before + coins[i][j]; // take or lose the coins
                    if (coins[i][j] < 0 && t > 0) { // or neutralise this robber
                        int prev;
                        if (i == 0 && j == 0) {
                            prev = t == 1 ? 0 : none;
                        } else {
                            prev = none;
                            if (i > 0) {
                                prev = Math.max(prev, best[i - 1][j][t - 1]);
                            }
                            if (j > 0) {
                                prev = Math.max(prev, best[i][j - 1][t - 1]);
                            }
                        }
                        v = Math.max(v, prev);
                    }
                    best[i][j][t] = v;
                }
            }
        }
        return Math.max(best[m - 1][n - 1][0], Math.max(best[m - 1][n - 1][1], best[m - 1][n - 1][2]));
    }
}
