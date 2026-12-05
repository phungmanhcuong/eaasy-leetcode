class Solution {
    public int numberOfSets(int n, int maxDistance, int[][] roads) {
        final int inf = Integer.MAX_VALUE / 4;
        int count = 0;
        for (int mask = 0; mask < (1 << n); mask++) { // the branches we keep
            int[][] d = new int[n][n];
            for (int[] row : d) {
                Arrays.fill(row, inf);
            }
            for (int i = 0; i < n; i++) {
                d[i][i] = 0;
            }
            for (int[] r : roads) {
                if ((mask >> r[0] & 1) == 1 && (mask >> r[1] & 1) == 1) { // both ends are kept
                    d[r[0]][r[1]] = Math.min(d[r[0]][r[1]], r[2]);
                    d[r[1]][r[0]] = Math.min(d[r[1]][r[0]], r[2]);
                }
            }
            for (int m = 0; m < n; m++) { // Floyd-Warshall: allow paths through branch m
                if ((mask >> m & 1) == 0) {
                    continue;
                }
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        d[i][j] = Math.min(d[i][j], d[i][m] + d[m][j]);
                    }
                }
            }
            boolean ok = true;
            for (int i = 0; i < n && ok; i++) {
                for (int j = 0; j < n && ok; j++) {
                    if ((mask >> i & 1) == 1 && (mask >> j & 1) == 1 && d[i][j] > maxDistance) {
                        ok = false;
                    }
                }
            }
            if (ok) {
                count++;
            }
        }
        return count;
    }
}
