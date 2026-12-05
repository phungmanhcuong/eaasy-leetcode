class Solution {
    public String reverseWords(String s) {
        char[] a = s.toCharArray();
        int start = 0; // first character of the current word
        for (int i = 0; i <= a.length; i++) {
            if (i == a.length || a[i] == ' ') { // the word a[start..i-1] ends here
                for (int lo = start, hi = i - 1; lo < hi; lo++, hi--) {
                    char t = a[lo];
                    a[lo] = a[hi];
                    a[hi] = t;
                }
                start = i + 1;
            }
        }
        return new String(a);
    }
}
