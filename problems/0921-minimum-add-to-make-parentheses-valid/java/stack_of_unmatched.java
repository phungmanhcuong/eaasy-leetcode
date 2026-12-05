class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == ')' && !stack.isEmpty() && stack.peek() == '(') {
                stack.pop(); // a matched pair disappears
            } else {
                stack.push(c);
            }
        }
        return stack.size(); // each unmatched bracket needs one partner
    }
}
