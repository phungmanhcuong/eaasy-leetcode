class Solution {
    private Boolean[][] memo;
    private String s;
    private String p;

    public boolean isMatch(String s, String p) {
        this.s = s;
        this.p = p;
        memo = new Boolean[s.length() + 1][p.length() + 1];
        return match(0, 0);
    }

    /** Does s[i..] match p[j..]? */
    private boolean match(int i, int j) {
        if (j == p.length()) {
            return i == s.length();
        }
        if (memo[i][j] != null) {
            return memo[i][j];
        }
        boolean first = i < s.length() && (p.charAt(j) == '.' || p.charAt(j) == s.charAt(i));
        boolean res;
        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            res = match(i, j + 2) // skip "x*"
                    || (first && match(i + 1, j)); // x* takes one character and stays available
        } else {
            res = first && match(i + 1, j + 1);
        }
        memo[i][j] = res;
        return res;
    }
}
