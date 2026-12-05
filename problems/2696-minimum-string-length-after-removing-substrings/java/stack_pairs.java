class Solution {
    public int minLength(String s) {
        StringBuilder stack = new StringBuilder();
        for (char c : s.toCharArray()) {
            int top = stack.length() - 1;
            if (top >= 0 && ((stack.charAt(top) == 'A' && c == 'B') || (stack.charAt(top) == 'C' && c == 'D'))) {
                stack.setLength(top); // "AB" or "CD" disappears
            } else {
                stack.append(c);
            }
        }
        return stack.length();
    }
}
