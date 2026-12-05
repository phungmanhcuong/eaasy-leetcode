class Solution {
    public int longestPalindromicSubsequence(String s, int k) {
        int n = s.length();
        int[][] next = new int[n][k + 1]; // row i + 1: best[i+1][j][c]
        int[][] cur = new int[n][k + 1];
        for (int i = n - 1; i >= 0; i--) {
            for (int c = 0; c <= k; c++) {
                cur[i][c] = 1; // one letter alone
            }
            for (int j = i + 1; j < n; j++) {
                int d = Math.abs(s.charAt(i) - s.charAt(j));
                int cost = Math.min(d, 26 - d); // the shorter way round the alphabet
                for (int c = 0; c <= k; c++) {
                    int best = Math.max(next[j][c], cur[j - 1][c]); // drop the left or the right end
                    if (cost <= c) {
                        int inner = j - 1 >= i + 1 ? next[j - 1][c - cost] : 0;
                        best = Math.max(best, inner + 2); // match the two ends
                    }
                    cur[j][c] = best;
                }
            }
            int[][] t = next;
            next = cur;
            cur = t;
        }
        return next[n - 1][k];
    }
}
