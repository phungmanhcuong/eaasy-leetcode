class Solution {
    private int score = 0;

    public int maximumGain(String s, int x, int y) {
        String rest = x >= y ? remove(s, 'a', 'b', x) : remove(s, 'b', 'a', y); // the better pair first
        if (x >= y) {
            remove(rest, 'b', 'a', y);
        } else {
            remove(rest, 'a', 'b', x);
        }
        return score;
    }

    /** Removes every "first second" pair with a stack, adds `points` for each, returns what is left. */
    private String remove(String s, char first, char second, int points) {
        StringBuilder stack = new StringBuilder();
        for (char c : s.toCharArray()) {
            int top = stack.length() - 1;
            if (c == second && top >= 0 && stack.charAt(top) == first) {
                stack.deleteCharAt(top);
                score += points;
            } else {
                stack.append(c);
            }
        }
        return stack.toString();
    }
}
