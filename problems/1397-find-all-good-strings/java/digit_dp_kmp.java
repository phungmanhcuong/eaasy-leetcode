class Solution {
    private static final int MOD = 1_000_000_007;
    private String s1;
    private String s2;
    private String evil;
    private int[][] next; // next[k][c]: matched length of evil after adding letter c when k letters were matched
    private Integer[][][][] memo;

    public int findGoodStrings(int n, String s1, String s2, String evil) {
        this.s1 = s1;
        this.s2 = s2;
        this.evil = evil;
        int m = evil.length();
        int[] fail = new int[m]; // KMP prefix function of evil
        for (int i = 1; i < m; i++) {
            int k = fail[i - 1];
            while (k > 0 && evil.charAt(i) != evil.charAt(k)) {
                k = fail[k - 1];
            }
            if (evil.charAt(i) == evil.charAt(k)) {
                k++;
            }
            fail[i] = k;
        }
        next = new int[m][26];
        for (int k = 0; k < m; k++) {
            for (int c = 0; c < 26; c++) {
                int j = k;
                while (j > 0 && evil.charAt(j) - 'a' != c) {
                    j = fail[j - 1];
                }
                next[k][c] = evil.charAt(j) - 'a' == c ? j + 1 : 0;
            }
        }
        memo = new Integer[n][2][2][m];
        return count(0, 1, 1, 0);
    }

    /** Strings for the positions from `pos` on; lowTight/highTight: the prefix still equals s1/s2's prefix. */
    private int count(int pos, int lowTight, int highTight, int matched) {
        if (matched == evil.length()) {
            return 0; // evil appeared
        }
        if (pos == s1.length()) {
            return 1;
        }
        if (memo[pos][lowTight][highTight][matched] != null) {
            return memo[pos][lowTight][highTight][matched];
        }
        char from = lowTight == 1 ? s1.charAt(pos) : 'a';
        char to = highTight == 1 ? s2.charAt(pos) : 'z';
        long total = 0;
        for (char c = from; c <= to; c++) {
            total += count(pos + 1,
                lowTight == 1 && c == from ? 1 : 0,
                highTight == 1 && c == to ? 1 : 0,
                next[matched][c - 'a']);
        }
        int res = (int) (total % MOD);
        memo[pos][lowTight][highTight][matched] = res;
        return res;
    }
}
