class Solution {
    public boolean isScramble(String s1, String s2) {
        int n = s1.length();
        // ok[len][i][j]: s2[j..j+len) is a scramble of s1[i..i+len)
        boolean[][][] ok = new boolean[n + 1][n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ok[1][i][j] = s1.charAt(i) == s2.charAt(j);
            }
        }
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                for (int j = 0; j + len <= n; j++) {
                    for (int k = 1; k < len && !ok[len][i][j]; k++) {
                        ok[len][i][j] = (ok[k][i][j] && ok[len - k][i + k][j + k])
                                || (ok[k][i][j + len - k] && ok[len - k][i + k][j]);
                    }
                }
            }
        }
        return ok[n][0][0];
    }
}
