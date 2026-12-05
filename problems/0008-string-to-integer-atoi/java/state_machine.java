class Solution {
    private static final int START = 0;
    private static final int SIGNED = 1;
    private static final int NUMBER = 2;
    private static final int END = 3;

    public int myAtoi(String s) {
        int state = START;
        boolean negative = false;
        long res = 0;
        for (int i = 0; i < s.length() && state != END; i++) {
            char c = s.charAt(i);
            if (c == ' ') {
                state = state == START ? START : END;
            } else if (c == '+' || c == '-') {
                if (state == START) {
                    negative = c == '-';
                    state = SIGNED;
                } else {
                    state = END;
                }
            } else if (Character.isDigit(c)) {
                state = NUMBER;
                res = Math.min(res * 10 + (c - '0'), 1L << 31); // cap at 2^31: enough to clamp both ways
            } else {
                state = END;
            }
        }
        if (negative) {
            return (int) -res; // -2^31 is exactly Integer.MIN_VALUE
        }
        return (int) Math.min(res, Integer.MAX_VALUE);
    }
}
