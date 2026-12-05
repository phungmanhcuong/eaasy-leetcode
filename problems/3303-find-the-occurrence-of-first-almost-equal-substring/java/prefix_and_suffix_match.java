class Solution {
    public int minStartingIndex(String s, String pattern) {
        int n = s.length();
        int m = pattern.length();
        int[] front = z(pattern + "#" + s); // front[m + 1 + i]: letters matching from the start of the window at i
        String rs = new StringBuilder(s).reverse().toString();
        String rp = new StringBuilder(pattern).reverse().toString();
        int[] back = z(rp + "#" + rs); // the same from the end of a window, on reversed strings
        for (int i = 0; i + m <= n; i++) {
            int f = front[m + 1 + i];
            int endInReversed = n - (i + m); // where this window's end sits in the reversed string
            int b = back[m + 1 + endInReversed];
            if (f + b >= m - 1) { // everything matches except at most one letter
                return i;
            }
        }
        return -1;
    }

    private int[] z(String s) {
        int len = s.length();
        int[] z = new int[len];
        for (int i = 1, l = 0, r = 0; i < len; i++) {
            if (i < r) {
                z[i] = Math.min(r - i, z[i - l]);
            }
            while (i + z[i] < len && s.charAt(z[i]) == s.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] > r) {
                l = i;
                r = i + z[i];
            }
        }
        return z;
    }
}
