class Solution {
    private int[][] memo;
    private String a;
    private String b;

    public int longestCommonSubsequence(String text1, String text2) {
        a = text1;
        b = text2;
        memo = new int[a.length()][b.length()];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return lcs(0, 0);
    }

    /** LCS of a[i..] and b[j..]. */
    private int lcs(int i, int j) {
        if (i == a.length() || j == b.length()) {
            return 0;
        }
        if (memo[i][j] >= 0) {
            return memo[i][j];
        }
        int res;
        if (a.charAt(i) == b.charAt(j)) {
            res = 1 + lcs(i + 1, j + 1);
        } else {
            res = Math.max(lcs(i + 1, j), lcs(i, j + 1));
        }
        memo[i][j] = res;
        return res;
    }
}
