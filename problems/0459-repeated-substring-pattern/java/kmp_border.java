class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        int[] fail = new int[n]; // fail[i]: length of the longest proper prefix of s[0..i] that is also its suffix
        int k = 0;
        for (int i = 1; i < n; i++) {
            while (k > 0 && s.charAt(i) != s.charAt(k)) {
                k = fail[k - 1];
            }
            if (s.charAt(i) == s.charAt(k)) {
                k++;
            }
            fail[i] = k;
        }
        int border = fail[n - 1];
        int period = n - border; // shifting s by this much maps it onto itself
        return border > 0 && n % period == 0;
    }
}
