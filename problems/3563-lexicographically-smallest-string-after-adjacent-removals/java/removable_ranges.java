class Solution {
    public String lexicographicallySmallestString(String s) {
        int n = s.length();
        boolean[][] gone = new boolean[n + 1][n + 1]; // gone[i][j]: s[i..j-1] can be removed completely
        for (int i = 0; i <= n; i++) {
            gone[i][i] = true; // the empty range
        }
        for (int len = 2; len <= n; len += 2) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len;
                for (int k = i + 1; k < j && !gone[i][j]; k += 2) { // s[i] pairs with s[k]
                    if (pair(s.charAt(i), s.charAt(k)) && gone[i + 1][k] && gone[k + 1][j]) {
                        gone[i][j] = true;
                    }
                }
            }
        }
        String[] best = new String[n + 1]; // best[i]: smallest string you can make from s[i..]
        best[n] = "";
        for (int i = n - 1; i >= 0; i--) {
            String b = s.charAt(i) + best[i + 1]; // keep s[i]
            for (int j = i + 2; j <= n; j += 2) {
                if (gone[i][j] && best[j].compareTo(b) < 0) {
                    b = best[j]; // remove s[i..j-1]
                }
            }
            best[i] = b;
        }
        return best[0];
    }

    private boolean pair(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25; // neighbours in the alphabet, 'a' and 'z' too
    }
}
