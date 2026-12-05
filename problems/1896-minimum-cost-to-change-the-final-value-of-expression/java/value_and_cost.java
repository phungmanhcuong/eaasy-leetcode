class Solution {
    public int minOperationsToFlip(String expression) {
        Deque<int[]> values = new ArrayDeque<>(); // {value, cost to flip it}
        Deque<Character> ops = new ArrayDeque<>();
        for (char ch : expression.toCharArray()) {
            if (ch == '(') {
                ops.push(ch);
            } else if (ch == ')') {
                ops.pop(); // the '(' : the bracket's value is already a single item
                combine(values, ops);
            } else if (ch == '&' || ch == '|') {
                ops.push(ch);
            } else {
                values.push(new int[] {ch - '0', 1}); // flipping a digit costs 1
                combine(values, ops);
            }
        }
        return values.peek()[1];
    }

    /** If an operator is waiting with two values ready, apply it (left to right, no precedence). */
    private void combine(Deque<int[]> values, Deque<Character> ops) {
        if (ops.isEmpty() || ops.peek() == '(' || values.size() < 2) {
            return;
        }
        char op = ops.pop();
        int[] b = values.pop();
        int[] a = values.pop();
        int value;
        int cost;
        if (op == '&') {
            value = a[0] & b[0];
            if (a[0] == 1 && b[0] == 1) {
                cost = Math.min(a[1], b[1]); // make either side 0
            } else if (a[0] == 0 && b[0] == 0) {
                cost = 1 + Math.min(a[1], b[1]); // change & to |, then make one side 1
            } else {
                cost = 1; // change & to |
            }
        } else {
            value = a[0] | b[0];
            if (a[0] == 0 && b[0] == 0) {
                cost = Math.min(a[1], b[1]); // make either side 1
            } else if (a[0] == 1 && b[0] == 1) {
                cost = 1 + Math.min(a[1], b[1]); // change | to &, then make one side 0
            } else {
                cost = 1; // change | to &
            }
        }
        values.push(new int[] {value, cost});
    }
}
