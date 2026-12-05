class Solution {
    public long maximumCoins(int[][] coins, int k) {
        int n = coins.length;
        long[][] segs = new long[n][];
        long[][] mirrored = new long[n][];
        for (int i = 0; i < n; i++) {
            segs[i] = new long[] {coins[i][0], coins[i][1], coins[i][2]};
            mirrored[i] = new long[] {-coins[i][1], -coins[i][0], coins[i][2]}; // flip the line
        }
        return Math.max(bestFromStarts(segs, k), bestFromStarts(mirrored, k));
    }

    /** Best window of k bags that starts at some segment's left end. */
    private long bestFromStarts(long[][] segs, int k) {
        Arrays.sort(segs, (a, b) -> Long.compare(a[0], b[0]));
        int n = segs.length;
        long best = 0;
        long full = 0; // coins of segments fully inside the window
        int j = 0; // first segment not fully inside
        for (int i = 0; i < n; i++) {
            long end = segs[i][0] + k - 1;
            while (j < n && segs[j][1] <= end) {
                full += (segs[j][1] - segs[j][0] + 1) * segs[j][2];
                j++;
            }
            long part = 0; // a segment cut by the window's end
            if (j < n && segs[j][0] <= end) {
                part = (end - segs[j][0] + 1) * segs[j][2];
            }
            best = Math.max(best, full + part);
            if (j > i) {
                full -= (segs[i][1] - segs[i][0] + 1) * segs[i][2]; // segment i leaves the window
            } else {
                j = i + 1; // segment i was only partly inside; nothing is counted in full
            }
        }
        return best;
    }
}
