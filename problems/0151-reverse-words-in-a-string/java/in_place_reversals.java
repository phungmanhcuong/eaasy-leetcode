class Solution {
    public String reverseWords(String s) {
        char[] a = s.toCharArray();
        int n = compact(a); // a[0..n-1]: words separated by single spaces
        reverse(a, 0, n - 1); // the words are now in the right order, each spelled backwards
        for (int start = 0; start < n; ) {
            int end = start;
            while (end < n && a[end] != ' ') {
                end++;
            }
            reverse(a, start, end - 1); // spell this word forwards again
            start = end + 1;
        }
        return new String(a, 0, n);
    }

    /** Removes leading, trailing and repeated spaces in place; returns the new length. */
    private int compact(char[] a) {
        int write = 0;
        for (int read = 0; read < a.length; read++) {
            if (a[read] != ' ') {
                a[write++] = a[read];
            } else if (write > 0 && a[write - 1] != ' ') {
                a[write++] = ' '; // keep one space after a word
            }
        }
        return write > 0 && a[write - 1] == ' ' ? write - 1 : write; // drop a trailing space
    }

    private void reverse(char[] a, int lo, int hi) {
        while (lo < hi) {
            char tmp = a[lo];
            a[lo++] = a[hi];
            a[hi--] = tmp;
        }
    }
}
