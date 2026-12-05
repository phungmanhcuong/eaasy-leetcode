class Solution {
    // character classes: 0 digit, 1 sign, 2 dot, 3 exponent letter
    // states: 0 start, 1 sign, 2 integer digits, 3 dot after digits, 4 dot without digits,
    //         5 fraction digits, 6 exponent letter, 7 exponent sign, 8 exponent digits
    private static final int[][] NEXT = {
        {2, 1, 4, -1}, // 0 start
        {2, -1, 4, -1}, // 1 sign
        {2, -1, 3, 6}, // 2 integer digits
        {5, -1, -1, 6}, // 3 "12."
        {5, -1, -1, -1}, // 4 "."
        {5, -1, -1, 6}, // 5 fraction digits
        {8, 7, -1, -1}, // 6 exponent letter
        {8, -1, -1, -1}, // 7 exponent sign
        {8, -1, -1, -1}, // 8 exponent digits
    };
    private static final boolean[] ACCEPT = {false, false, true, true, false, true, false, false, true};

    public boolean isNumber(String s) {
        int state = 0;
        for (char c : s.toCharArray()) {
            int kind;
            if (Character.isDigit(c)) {
                kind = 0;
            } else if (c == '+' || c == '-') {
                kind = 1;
            } else if (c == '.') {
                kind = 2;
            } else if (c == 'e' || c == 'E') {
                kind = 3;
            } else {
                return false;
            }
            state = NEXT[state][kind];
            if (state < 0) {
                return false;
            }
        }
        return ACCEPT[state];
    }
}
