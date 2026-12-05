class Solution {
    public String makeSmallestPalindrome(String s) {
        char[] a = s.toCharArray();
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            char c = (char) Math.min(a[i], a[j]); // one change, and the smaller letter
            a[i] = c;
            a[j] = c;
        }
        return new String(a);
    }
}
