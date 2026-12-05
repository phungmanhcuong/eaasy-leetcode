class Solution {
    public boolean checkValidString(String s) {
        Deque<Integer> open = new ArrayDeque<>(); // positions of unmatched '('
        Deque<Integer> stars = new ArrayDeque<>(); // positions of unused '*'
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                open.push(i);
            } else if (c == '*') {
                stars.push(i);
            } else if (!open.isEmpty()) {
                open.pop(); // prefer a real '(' for a ')': stars stay flexible
            } else if (!stars.isEmpty()) {
                stars.pop(); // a star to the left acts as '('
            } else {
                return false;
            }
        }
        // every remaining '(' needs a star to its right acting as ')'
        while (!open.isEmpty() && !stars.isEmpty()) {
            if (open.pop() > stars.pop()) {
                return false; // the latest star lies before this '('
            }
        }
        return open.isEmpty();
    }
}
