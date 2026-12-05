class Solution {
    public String longestPalindrome(String s) {
        int start = 0;
        int len = 0;
        for (int i = 0; i < s.length(); i++) {
            int odd = expand(s, i, i); // centre is a character
            int even = expand(s, i, i + 1); // centre is between two characters
            int cur = Math.max(odd, even);
            if (cur > len) {
                len = cur;
                start = i - (cur - 1) / 2;
            }
        }
        return s.substring(start, start + len);
    }

    /** Length of the longest palindrome whose centre is between lo and hi (inclusive ends). */
    private int expand(String s, int lo, int hi) {
        while (lo >= 0 && hi < s.length() && s.charAt(lo) == s.charAt(hi)) {
            lo--;
            hi++;
        }
        return hi - lo - 1;
    }
}
