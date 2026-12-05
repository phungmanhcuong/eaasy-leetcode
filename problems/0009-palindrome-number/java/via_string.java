class Solution {
    public boolean isPalindrome(int x) {
        String s = Integer.toString(x);
        for (int lo = 0, hi = s.length() - 1; lo < hi; lo++, hi--) {
            if (s.charAt(lo) != s.charAt(hi)) {
                return false;
            }
        }
        return true;
    }
}
