class Solution {
    public int scoreOfParentheses(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0); // the score collected at the outermost level
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(0); // a new group starts with an empty inside
            } else {
                int inner = stack.pop();
                int outer = stack.pop();
                stack.push(outer + Math.max(2 * inner, 1)); // "()" is 1, "(A)" is 2 * A; add to the surrounding level
            }
        }
        return stack.pop();
    }
}
