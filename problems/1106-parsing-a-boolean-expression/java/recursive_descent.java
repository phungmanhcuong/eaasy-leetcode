class Solution {
    private String s;
    private int pos;

    public boolean parseBoolExpr(String expression) {
        s = expression;
        pos = 0;
        return parse();
    }

    /** expr := 't' | 'f' | op '(' expr (',' expr)* ')' */
    private boolean parse() {
        char c = s.charAt(pos++);
        if (c == 't') {
            return true;
        }
        if (c == 'f') {
            return false;
        }
        pos++; // '('
        boolean result = c == '&'; // neutral element: true for AND, false for OR
        while (true) {
            boolean operand = parse(); // always parse it: the position must advance past every operand
            if (c == '&') {
                result &= operand;
            } else if (c == '|') {
                result |= operand;
            } else {
                result = !operand;
            }
            if (s.charAt(pos++) == ')') { // consumes ',' or ')'
                return result;
            }
        }
    }
}
