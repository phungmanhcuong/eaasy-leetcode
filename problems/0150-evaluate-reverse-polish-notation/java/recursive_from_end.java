class Solution {
    private String[] tokens;
    private int pos; // index of the next token to read, moving right to left

    public int evalRPN(String[] tokens) {
        this.tokens = tokens;
        pos = tokens.length - 1;
        return eval();
    }

    /** Evaluates the sub-expression that ENDS at tokens[pos] and moves pos in front of it. */
    private int eval() {
        String t = tokens[pos--];
        if (t.length() > 1 || Character.isDigit(t.charAt(0))) {
            return Integer.parseInt(t);
        }
        int right = eval(); // read backwards, the right operand comes first
        int left = eval();
        return switch (t) {
            case "+" -> left + right;
            case "-" -> left - right;
            case "*" -> left * right;
            default -> left / right;
        };
    }
}
