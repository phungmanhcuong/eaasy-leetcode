class Solution {
    public int minimumChanges(String s, int k) {
        int n = s.length();
        final int inf = Integer.MAX_VALUE / 2;
        int[][] cost = new int[n][n + 1]; // cost[i][j]: fewest changes to make s[i..j-1] a semi-palindrome
        for (int i = 0; i < n; i++) {
            for (int j = i + 2; j <= n; j++) { // length 1 can never be a semi-palindrome
                int len = j - i;
                int best = inf;
                for (int d = 1; d < len; d++) {
                    if (len % d != 0) {
                        continue;
                    }
                    int changes = 0;
                    for (int r = 0; r < d; r++) { // letters r, r+d, r+2d, ... must form a palindrome
                        int lo = i + r;
                        int hi = i + len - d + r;
                        while (lo < hi) {
                            if (s.charAt(lo) != s.charAt(hi)) {
                                changes++;
                            }
                            lo += d;
                            hi -= d;
                        }
                    }
                    best = Math.min(best, changes);
                }
                cost[i][j] = best;
            }
        }
        int[][] dp = new int[n + 1][k + 1]; // dp[i][p]: first i letters cut into p pieces
        for (int[] row : dp) {
            Arrays.fill(row, inf);
        }
        dp[0][0] = 0;
        for (int i = 2; i <= n; i++) {
            for (int p = 1; p <= k; p++) {
                for (int start = 0; start + 2 <= i; start++) { // the last piece is s[start..i-1]
                    if (dp[start][p - 1] < inf) {
                        dp[i][p] = Math.min(dp[i][p], dp[start][p - 1] + cost[start][i]);
                    }
                }
            }
        }
        return dp[n][k];
    }
}
