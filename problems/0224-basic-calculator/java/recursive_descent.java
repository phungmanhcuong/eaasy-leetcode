class Solution {
    private String s;
    private int pos;

    public int calculate(String s) {
        this.s = s;
        pos = 0;
        return expression();
    }

    /** expression = [sign] term { ('+' | '-') term } ; stops at ')' or at the end. */
    private int expression() {
        int result = 0;
        int sign = 1;
        while (pos < s.length()) {
            char c = s.charAt(pos);
            if (c == ' ') {
                pos++;
            } else if (c == '+' || c == '-') {
                sign = c == '+' ? 1 : -1;
                pos++;
            } else if (c == ')') {
                break; // the caller consumes the closing parenthesis
            } else {
                result += sign * term();
                sign = 1;
            }
        }
        return result;
    }

    /** term = number | '(' expression ')'. */
    private int term() {
        if (s.charAt(pos) == '(') {
            pos++; // '('
            int value = expression();
            pos++; // ')'
            return value;
        }
        int value = 0;
        while (pos < s.length() && Character.isDigit(s.charAt(pos))) {
            value = value * 10 + (s.charAt(pos++) - '0');
        }
        return value;
    }
}
