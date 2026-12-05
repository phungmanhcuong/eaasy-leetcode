class Solution {
    public int maxSizeSlices(int[] slices) {
        int m = slices.length;
        int n = m / 3;
        // on a circle the first and last slices touch: leave out one of them
        return Math.max(best(slices, 0, m - 2, n), best(slices, 1, m - 1, n));
    }

    /** Most total size choosing exactly n slices from slices[from..to], no two next to each other. */
    private int best(int[] s, int from, int to, int n) {
        final int none = Integer.MIN_VALUE / 2;
        int[] prev2 = new int[n + 1]; // up to two positions back
        int[] prev1 = new int[n + 1]; // up to one position back
        Arrays.fill(prev2, none);
        Arrays.fill(prev1, none);
        prev2[0] = 0;
        prev1[0] = 0;
        for (int i = from; i <= to; i++) {
            int[] cur = new int[n + 1];
            cur[0] = 0;
            for (int k = 1; k <= n; k++) {
                // skip slice i, or take it (then slice i - 1 must be skipped)
                cur[k] = Math.max(prev1[k], prev2[k - 1] + s[i]);
            }
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1[n];
    }
}
