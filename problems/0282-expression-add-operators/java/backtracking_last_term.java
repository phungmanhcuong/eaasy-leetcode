class Solution {
    private String num;
    private long target;
    private final List<String> res = new ArrayList<>();

    public List<String> addOperators(String num, int target) {
        this.num = num;
        this.target = target;
        build(0, 0, 0, new StringBuilder());
        return res;
    }

    /**
     * pos: next digit to use; value: value of the expression so far;
     * last: the last term of that expression (with its sign), needed when a '*' follows.
     */
    private void build(int pos, long value, long last, StringBuilder expr) {
        if (pos == num.length()) {
            if (value == target) {
                res.add(expr.toString());
            }
            return;
        }
        int len = expr.length();
        long operand = 0;
        for (int end = pos; end < num.length(); end++) {
            if (end > pos && num.charAt(pos) == '0') {
                break; // an operand with several digits may not start with 0
            }
            operand = operand * 10 + (num.charAt(end) - '0');
            if (pos == 0) {
                expr.append(operand); // the first operand has no operator in front
                build(end + 1, operand, operand, expr);
                expr.setLength(len);
                continue;
            }
            expr.append('+').append(operand);
            build(end + 1, value + operand, operand, expr);
            expr.setLength(len);

            expr.append('-').append(operand);
            build(end + 1, value - operand, -operand, expr);
            expr.setLength(len);

            expr.append('*').append(operand);
            // '*' binds tighter: take the last term back out and put (last * operand) in its place
            build(end + 1, value - last + last * operand, last * operand, expr);
            expr.setLength(len);
        }
    }
}
