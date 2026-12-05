class Solution {
    public int countPalindromicSubsequences(String s) {
        final int mod = 1_000_000_007;
        int n = s.length();
        // next[i]: the next index after i holding the same letter (n if none); prev[i]: the previous one (-1)
        int[] next = new int[n];
        int[] prev = new int[n];
        int[] last = new int[26];
        Arrays.fill(last, -1);
        for (int i = 0; i < n; i++) {
            prev[i] = last[s.charAt(i) - 'a'];
            last[s.charAt(i) - 'a'] = i;
        }
        Arrays.fill(last, n);
        for (int i = n - 1; i >= 0; i--) {
            next[i] = last[s.charAt(i) - 'a'];
            last[s.charAt(i) - 'a'] = i;
        }
        long[][] dp = new long[n][n]; // dp[i][j]: distinct non-empty palindromic subsequences of s[i..j]
        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;
            for (int j = i + 1; j < n; j++) {
                long inner = i + 1 <= j - 1 ? dp[i + 1][j - 1] : 0;
                long value;
                if (s.charAt(i) != s.charAt(j)) {
                    value = dp[i + 1][j] + dp[i][j - 1] - inner; // inclusion-exclusion
                } else {
                    int lo = next[i]; // first inner copy of the outer letter
                    int hi = prev[j]; // last inner copy
                    if (lo > hi) {
                        value = 2 * inner + 2; // none inside: also "c" and "cc" are new
                    } else if (lo == hi) {
                        value = 2 * inner + 1; // one inside: "c" was already counted
                    } else {
                        long between = lo + 1 <= hi - 1 ? dp[lo + 1][hi - 1] : 0;
                        value = 2 * inner - between; // "c X c" for X between the inner copies was already counted
                    }
                }
                dp[i][j] = ((value % mod) + mod) % mod;
            }
        }
        return (int) dp[0][n - 1];
    }
}
