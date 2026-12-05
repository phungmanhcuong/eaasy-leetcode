class Solution {
    public int minTravelTime(int l, int n, int k, int[] position, int[] time) {
        long[] pre = new long[n + 1]; // prefix sums of time
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + time[i];
        }
        final long inf = Long.MAX_VALUE / 4;
        // best[j][p][m]: least time up to kept sign j, previous kept sign p (p = j for the first sign), m merges used
        long[][][] best = new long[n][n][k + 1];
        for (long[][] a : best) {
            for (long[] b : a) {
                Arrays.fill(b, inf);
            }
        }
        best[0][0][0] = 0;
        for (int j = 0; j < n - 1; j++) {
            for (int p = 0; p <= j; p++) {
                long speed = j == 0 ? time[0] : pre[j + 1] - pre[p + 1]; // times from p + 1 to j add up
                for (int m = 0; m <= k; m++) {
                    long cur = best[j][p][m];
                    if (cur >= inf) {
                        continue;
                    }
                    for (int nx = j + 1; nx < n && m + (nx - j - 1) <= k; nx++) { // merge every sign in between
                        long cost = cur + (long) (position[nx] - position[j]) * speed;
                        int nm = m + nx - j - 1;
                        if (cost < best[nx][j][nm]) {
                            best[nx][j][nm] = cost;
                        }
                    }
                }
            }
        }
        long ans = inf;
        for (int p = 0; p < n; p++) {
            ans = Math.min(ans, best[n - 1][p][k]); // exactly k merges
        }
        return (int) ans;
    }
}
