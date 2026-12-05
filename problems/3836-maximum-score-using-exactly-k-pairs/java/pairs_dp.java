class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        int m = nums2.length;
        final long none = Long.MIN_VALUE / 4; // "cannot be done"
        long[][] prev = new long[n + 1][m + 1]; // t - 1 pairs
        for (int t = 1; t <= k; t++) {
            long[][] cur = new long[n + 1][m + 1];
            for (long[] row : cur) {
                Arrays.fill(row, none);
            }
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    long best = Math.max(cur[i - 1][j], cur[i][j - 1]); // skip one of the last numbers
                    if (prev[i - 1][j - 1] != none) {
                        best = Math.max(best, prev[i - 1][j - 1] + (long) nums1[i - 1] * nums2[j - 1]); // pair them
                    }
                    cur[i][j] = best;
                }
            }
            prev = cur;
        }
        return prev[n][m];
    }
}
