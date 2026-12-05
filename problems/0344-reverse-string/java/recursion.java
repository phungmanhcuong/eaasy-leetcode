class Solution {
    public void reverseString(char[] s) {
        reverse(s, 0, s.length - 1);
    }

    private void reverse(char[] s, int lo, int hi) {
        if (lo >= hi) {
            return; // zero or one character left: nothing to do
        }
        char tmp = s[lo];
        s[lo] = s[hi];
        s[hi] = tmp;
        reverse(s, lo + 1, hi - 1);
    }
}
