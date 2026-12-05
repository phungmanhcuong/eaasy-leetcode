class Solution {
    public int longestValidParentheses(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1); // the index just before the current valid stretch
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
                continue;
            }
            stack.pop(); // match the latest opener (or remove the old boundary)
            if (stack.isEmpty()) {
                stack.push(i); // unmatched closer: it is the new boundary
            } else {
                best = Math.max(best, i - stack.peek()); // everything after the top is valid
            }
        }
        return best;
    }
}
