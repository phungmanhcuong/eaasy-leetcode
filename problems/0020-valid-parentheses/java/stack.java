class Solution {
    public boolean isValid(String s) {
        if (s.length() % 2 == 1) {
            return false; // pairs need an even length
        }
        Deque<Character> expected = new ArrayDeque<>(); // closers still owed, innermost on top
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(' -> expected.push(')');
                case '[' -> expected.push(']');
                case '{' -> expected.push('}');
                default -> {
                    if (expected.isEmpty() || expected.pop() != c) {
                        return false;
                    }
                }
            }
        }
        return expected.isEmpty();
    }
}
