class Solution {
    private static final int MOD = 1_000_000_007;
    private String s;
    private Long[] memo;

    public int numDecodings(String s) {
        this.s = s;
        memo = new Long[s.length() + 1];
        return (int) ways(0);
    }

    /** Ways to decode the suffix that starts at i. */
    private long ways(int i) {
        if (i == s.length()) {
            return 1;
        }
        if (memo[i] != null) {
            return memo[i];
        }
        long res = single(s.charAt(i)) * ways(i + 1) % MOD;
        if (i + 1 < s.length()) {
            res = (res + pair(s.charAt(i), s.charAt(i + 1)) * ways(i + 2)) % MOD;
        }
        memo[i] = res;
        return res;
    }

    private long single(char c) {
        if (c == '*') {
            return 9;
        }
        return c == '0' ? 0 : 1;
    }

    private long pair(char a, char b) {
        if (a == '*' && b == '*') {
            return 15;
        }
        if (a == '*') {
            return b <= '6' ? 2 : 1;
        }
        if (b == '*') {
            if (a == '1') {
                return 9;
            }
            return a == '2' ? 6 : 0;
        }
        int value = (a - '0') * 10 + (b - '0');
        return value >= 10 && value <= 26 ? 1 : 0;
    }
}
