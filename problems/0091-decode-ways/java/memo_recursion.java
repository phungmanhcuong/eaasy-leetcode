class Solution {
    private Integer[] memo;
    private String s;

    public int numDecodings(String s) {
        this.s = s;
        memo = new Integer[s.length()];
        return ways(0);
    }

    /** Number of ways to decode s[i..]. */
    private int ways(int i) {
        if (i == s.length()) {
            return 1; // everything is decoded: one complete way
        }
        if (s.charAt(i) == '0') {
            return 0; // no letter starts with 0
        }
        if (memo[i] != null) {
            return memo[i];
        }
        int res = ways(i + 1); // take one digit
        if (i + 1 < s.length() && (s.charAt(i) == '1' || (s.charAt(i) == '2' && s.charAt(i + 1) <= '6'))) {
            res += ways(i + 2); // take two digits
        }
        memo[i] = res;
        return res;
    }
}
