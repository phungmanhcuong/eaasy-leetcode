class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        // ok[i][j]: the first i characters of s match the first j characters of p
        boolean[][] ok = new boolean[m + 1][n + 1];
        ok[0][0] = true;
        for (int j = 2; j <= n; j++) {
            ok[0][j] = p.charAt(j - 1) == '*' && ok[0][j - 2]; // "x*" may stand for nothing
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    char rep = p.charAt(j - 2); // the character the star repeats
                    boolean zero = ok[i][j - 2]; // use "x*" zero times
                    boolean more = (rep == '.' || rep == s.charAt(i - 1)) && ok[i - 1][j]; // x* takes s[i-1]
                    ok[i][j] = zero || more;
                } else {
                    ok[i][j] = (pc == '.' || pc == s.charAt(i - 1)) && ok[i - 1][j - 1];
                }
            }
        }
        return ok[m][n];
    }
}
