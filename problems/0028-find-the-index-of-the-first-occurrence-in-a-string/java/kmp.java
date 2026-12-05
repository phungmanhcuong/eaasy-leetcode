class Solution {
    public int strStr(String haystack, String needle) {
        int m = needle.length();
        // fail[i]: length of the longest proper prefix of needle[0..i] that is also its suffix
        int[] fail = new int[m];
        for (int i = 1, k = 0; i < m; i++) {
            while (k > 0 && needle.charAt(i) != needle.charAt(k)) {
                k = fail[k - 1];
            }
            if (needle.charAt(i) == needle.charAt(k)) {
                k++;
            }
            fail[i] = k;
        }
        // k = number of needle characters matched so far; the haystack index never goes back
        for (int i = 0, k = 0; i < haystack.length(); i++) {
            while (k > 0 && haystack.charAt(i) != needle.charAt(k)) {
                k = fail[k - 1]; // fall back to the next shorter prefix that still fits
            }
            if (haystack.charAt(i) == needle.charAt(k)) {
                k++;
            }
            if (k == m) {
                return i - m + 1;
            }
        }
        return -1;
    }
}
