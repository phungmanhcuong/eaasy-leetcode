class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        boolean[][] pal = new boolean[n][n]; // pal[i][j]: s[i..j] is a palindrome
        int start = 0;
        int len = 1;
        for (int i = n - 1; i >= 0; i--) { // i downwards, so pal[i + 1][...] is ready
            for (int j = i; j < n; j++) {
                pal[i][j] = s.charAt(i) == s.charAt(j) && (j - i < 2 || pal[i + 1][j - 1]);
                if (pal[i][j] && j - i + 1 > len) {
                    len = j - i + 1;
                    start = i;
                }
            }
        }
        return s.substring(start, start + len);
    }
}
