class Solution {
    public int longestValidParentheses(String s) {
        return Math.max(scan(s, 0, 1, '('), scan(s, s.length() - 1, -1, ')'));
    }

    /** One pass in direction `step`; `opener` is the bracket that opens in that direction. */
    private int scan(String s, int start, int step, char opener) {
        int open = 0;
        int close = 0;
        int best = 0;
        for (int i = start; i >= 0 && i < s.length(); i += step) {
            if (s.charAt(i) == opener) {
                open++;
            } else {
                close++;
            }
            if (open == close) {
                best = Math.max(best, 2 * close); // balanced since the last reset
            } else if (close > open) {
                open = 0; // a closer too many: nothing valid can cross this point
                close = 0;
            }
        }
        return best;
    }
}
