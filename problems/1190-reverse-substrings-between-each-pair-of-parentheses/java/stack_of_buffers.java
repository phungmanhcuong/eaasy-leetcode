class Solution {
    public String reverseParentheses(String s) {
        Deque<StringBuilder> stack = new ArrayDeque<>();
        StringBuilder current = new StringBuilder(); // the text of the innermost open group
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(current); // suspend the outer group
                current = new StringBuilder();
            } else if (c == ')') {
                current.reverse(); // the group is complete: reverse it
                current = stack.pop().append(current); // and continue the outer group with it
            } else {
                current.append(c);
            }
        }
        return current.toString();
    }
}
