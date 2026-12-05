class Solution {
    public void reverseString(char[] s) {
        for (int lo = 0, hi = s.length - 1; lo < hi; lo++, hi--) {
            char tmp = s[lo];
            s[lo] = s[hi];
            s[hi] = tmp;
        }
    }
}
