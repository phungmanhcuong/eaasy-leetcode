class Solution {
    public int longestPalindrome(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[] startS = longestFromEachStart(s); // longest palindrome in s starting at i
        String revT = new StringBuilder(t).reverse().toString();
        int[] endT = longestFromEachStart(revT); // in t, ending at m - 1 - i
        int best = 0;
        for (int v : startS) {
            best = Math.max(best, v); // a palindrome from s alone
        }
        for (int v : endT) {
            best = Math.max(best, v); // or from t alone
        }
        // match[i][j]: how far s going left from i matches t going right from j
        int[][] match = new int[n + 1][m + 1];
        for (int i = 0; i < n; i++) {
            for (int j = m - 1; j >= 0; j--) {
                if (s.charAt(i) == t.charAt(j)) {
                    match[i + 1][j] = (i > 0 && j + 1 < m ? match[i][j + 1] : 0) + 1;
                    int len = match[i + 1][j];
                    int middleS = i + 1 < n ? startS[i + 1] : 0; // middle taken from s, right after A
                    int middleT = j - 1 >= 0 ? endT[m - j] : 0; // or from t, right before B
                    best = Math.max(best, 2 * len + Math.max(middleS, middleT));
                }
            }
        }
        return best;
    }

    /** For each start index, the length of the longest palindrome starting there. */
    private int[] longestFromEachStart(String s) {
        int n = s.length();
        int[] best = new int[n];
        for (int center = 0; center < 2 * n - 1; center++) {
            int l = center / 2;
            int r = l + center % 2;
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                best[l] = Math.max(best[l], r - l + 1);
                l--;
                r++;
            }
        }
        return best;
    }
}
