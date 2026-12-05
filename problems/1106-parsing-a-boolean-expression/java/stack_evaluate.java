class Solution {
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : expression.toCharArray()) {
            if (c == ',') {
                continue;
            }
            if (c != ')') {
                stack.push(c); // operators, '(' and the values t / f
                continue;
            }
            boolean hasTrue = false;
            boolean hasFalse = false;
            while (stack.peek() != '(') { // the operands of the innermost open operator
                if (stack.pop() == 't') {
                    hasTrue = true;
                } else {
                    hasFalse = true;
                }
            }
            stack.pop(); // '('
            char op = stack.pop();
            boolean value;
            if (op == '&') {
                value = !hasFalse;
            } else if (op == '|') {
                value = hasTrue;
            } else {
                value = hasFalse; // '!': its single operand was false
            }
            stack.push(value ? 't' : 'f');
        }
        return stack.peek() == 't';
    }
}
