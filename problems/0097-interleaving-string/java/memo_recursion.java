class Solution {
    private String s1;
    private String s2;
    private String s3;
    private Boolean[][] memo;

    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) {
            return false;
        }
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
        memo = new Boolean[s1.length() + 1][s2.length() + 1];
        return can(0, 0);
    }

    /** Can s1[i..] and s2[j..] be interleaved into s3[i + j..]? */
    private boolean can(int i, int j) {
        if (i == s1.length() && j == s2.length()) {
            return true;
        }
        if (memo[i][j] != null) {
            return memo[i][j];
        }
        char want = s3.charAt(i + j);
        boolean res = (i < s1.length() && s1.charAt(i) == want && can(i + 1, j))
                || (j < s2.length() && s2.charAt(j) == want && can(i, j + 1));
        memo[i][j] = res;
        return res;
    }
}
