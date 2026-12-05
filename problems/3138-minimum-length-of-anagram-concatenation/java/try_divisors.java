class Solution {
    public int minAnagramLength(String s) {
        int n = s.length();
        for (int len = 1; len <= n; len++) {
            if (n % len == 0 && allSame(s, len)) {
                return len;
            }
        }
        return n;
    }

    /** Do all blocks of this length have the same letter counts? */
    private boolean allSame(String s, int len) {
        int[] first = counts(s, 0, len);
        for (int i = len; i < s.length(); i += len) {
            if (!Arrays.equals(first, counts(s, i, len))) {
                return false;
            }
        }
        return true;
    }

    private int[] counts(String s, int start, int len) {
        int[] c = new int[26];
        for (int i = start; i < start + len; i++) {
            c[s.charAt(i) - 'a']++;
        }
        return c;
    }
}
