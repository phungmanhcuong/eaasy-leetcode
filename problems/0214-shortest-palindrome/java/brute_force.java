class Solution {
    public String shortestPalindrome(String s) {
        int n = s.length();
        String rev = new StringBuilder(s).reverse().toString();
        for (int keep = n; keep >= 0; keep--) {
            // s[0..keep) is a palindrome exactly when it equals the last `keep` characters of rev
            if (s.startsWith(rev.substring(n - keep))) {
                return rev.substring(0, n - keep) + s;
            }
        }
        return s; // not reached: keep = 0 always matches
    }
}
