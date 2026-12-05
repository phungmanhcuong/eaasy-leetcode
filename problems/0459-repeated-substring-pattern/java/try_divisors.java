class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        for (int len = 1; len <= n / 2; len++) { // length of the repeated block
            if (n % len != 0) {
                continue;
            }
            boolean ok = true;
            for (int i = len; i < n && ok; i++) {
                ok = s.charAt(i) == s.charAt(i - len); // every character equals the one a block earlier
            }
            if (ok) {
                return true;
            }
        }
        return false;
    }
}
