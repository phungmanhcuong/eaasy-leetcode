class Solution {
    public int minimumDeleteSum(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[] dp = new int[n + 1]; // dp[j]: cost to make s1[0..i) and s2[0..j) equal, for the current i
        for (int j = 1; j <= n; j++) {
            dp[j] = dp[j - 1] + s2.charAt(j - 1); // against the empty prefix of s1: delete everything
        }
        for (int i = 1; i <= m; i++) {
            int diag = dp[0]; // dp[i - 1][j - 1]
            dp[0] += s1.charAt(i - 1);
            for (int j = 1; j <= n; j++) {
                int up = dp[j]; // dp[i - 1][j]
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = diag; // keep both characters
                } else {
                    dp[j] = Math.min(up + s1.charAt(i - 1), dp[j - 1] + s2.charAt(j - 1)); // delete one of them
                }
                diag = up;
            }
        }
        return dp[n];
    }
}
