class Solution {
    public int longestPalindrome(String word1, String word2) {
        String s = word1 + word2;
        int n = s.length();
        int m = word1.length();
        int[][] lps = new int[n][n]; // lps[i][j]: longest palindromic subsequence of s[i..j]
        int best = 0;
        for (int i = n - 1; i >= 0; i--) {
            lps[i][i] = 1;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    lps[i][j] = lps[i + 1][j - 1] + 2;
                    if (i < m && j >= m) { // the outer pair uses one letter from each word
                        best = Math.max(best, lps[i][j]);
                    }
                } else {
                    lps[i][j] = Math.max(lps[i + 1][j], lps[i][j - 1]);
                }
            }
        }
        return best;
    }
}
