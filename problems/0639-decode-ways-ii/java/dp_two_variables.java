class Solution {
    private static final int MOD = 1_000_000_007;

    public int numDecodings(String s) {
        long prev2 = 1; // ways to decode the prefix that ends two characters back (the empty prefix at first)
        long prev1 = single(s.charAt(0)); // ways to decode the prefix that ends one character back
        for (int i = 1; i < s.length(); i++) {
            long cur = (prev1 * single(s.charAt(i)) + prev2 * pair(s.charAt(i - 1), s.charAt(i))) % MOD;
            prev2 = prev1;
            prev1 = cur;
        }
        return (int) prev1;
    }

    /** Ways to read one character as a letter. */
    private int single(char c) {
        if (c == '*') {
            return 9; // 1..9
        }
        return c == '0' ? 0 : 1;
    }

    /** Ways to read two characters as one letter (10..26). */
    private int pair(char a, char b) {
        if (a == '*' && b == '*') {
            return 15; // 11..19 and 21..26
        }
        if (a == '*') {
            return b <= '6' ? 2 : 1; // 1b always; 2b only when b <= 6
        }
        if (b == '*') {
            if (a == '1') {
                return 9; // 11..19
            }
            return a == '2' ? 6 : 0; // 21..26
        }
        int value = (a - '0') * 10 + (b - '0');
        return value >= 10 && value <= 26 ? 1 : 0;
    }
}
