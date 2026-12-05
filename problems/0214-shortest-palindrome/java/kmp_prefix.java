class Solution {
    public String shortestPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        String t = s + "#" + rev; // '#' does not occur in s, so a border cannot cross it
        int[] fail = new int[t.length()]; // fail[i]: longest proper prefix of t[0..i] that is also its suffix
        for (int i = 1, k = 0; i < t.length(); i++) {
            while (k > 0 && t.charAt(i) != t.charAt(k)) {
                k = fail[k - 1];
            }
            if (t.charAt(i) == t.charAt(k)) {
                k++;
            }
            fail[i] = k;
        }
        int keep = fail[t.length() - 1]; // length of the longest palindromic prefix of s
        return rev.substring(0, s.length() - keep) + s; // mirror the rest in front
    }
}
