class Solution {
    public int repeatedStringMatch(String a, String b) {
        int n = a.length();
        int m = b.length();
        int[] fail = new int[m]; // fail[i]: longest proper prefix of b[0..i] that is also its suffix
        for (int i = 1, k = 0; i < m; i++) {
            while (k > 0 && b.charAt(i) != b.charAt(k)) {
                k = fail[k - 1];
            }
            if (b.charAt(i) == b.charAt(k)) {
                k++;
            }
            fail[i] = k;
        }
        // scan the text a a a ...; a match must start inside the first copy, so n + m characters suffice
        for (int i = 0, k = 0; i < n + m; i++) {
            char c = a.charAt(i % n);
            while (k > 0 && c != b.charAt(k)) {
                k = fail[k - 1];
            }
            if (c == b.charAt(k)) {
                k++;
            }
            if (k == m) {
                return i / n + 1; // the match ends at text position i: that many copies are needed
            }
        }
        return -1;
    }
}
