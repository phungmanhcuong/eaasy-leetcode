class Solution {
    public boolean validPalindrome(String s) {
        return check(s, 0, s.length() - 1, 1);
    }

    /** Can s[lo..hi] become a palindrome with at most `deletions` deletions? */
    private boolean check(String s, int lo, int hi, int deletions) {
        while (lo < hi && s.charAt(lo) == s.charAt(hi)) { // matching ends cost nothing
            lo++;
            hi--;
        }
        if (lo >= hi) {
            return true;
        }
        if (deletions == 0) {
            return false;
        }
        return check(s, lo + 1, hi, deletions - 1) || check(s, lo, hi - 1, deletions - 1);
    }
}
