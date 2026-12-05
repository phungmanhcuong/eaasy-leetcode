class Solution {
    public int maxBuilding(int n, int[][] restrictions) {
        int r = restrictions.length;
        long[][] lim = new long[r + 1][2];
        lim[0] = new long[] {1, 0}; // building 1 must have height 0
        for (int i = 0; i < r; i++) {
            lim[i + 1] = new long[] {restrictions[i][0], restrictions[i][1]};
        }
        Arrays.sort(lim, (a, b) -> Long.compare(a[0], b[0]));
        for (int i = 1; i <= r; i++) { // a limit can be no higher than the one before plus the distance
            lim[i][1] = Math.min(lim[i][1], lim[i - 1][1] + lim[i][0] - lim[i - 1][0]);
        }
        for (int i = r - 1; i >= 0; i--) { // ... nor than the one after plus the distance
            lim[i][1] = Math.min(lim[i][1], lim[i + 1][1] + lim[i + 1][0] - lim[i][0]);
        }
        long best = 0;
        for (int i = 0; i < r; i++) {
            long gap = lim[i + 1][0] - lim[i][0];
            long h1 = lim[i][1];
            long h2 = lim[i + 1][1];
            // climb from both ends toward each other: they meet at this height
            best = Math.max(best, (h1 + h2 + gap) / 2);
        }
        best = Math.max(best, lim[r][1] + n - lim[r][0]); // after the last limit, keep climbing
        return (int) best;
    }
}
