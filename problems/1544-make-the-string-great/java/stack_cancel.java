class Solution {
    public String makeGood(String s) {
        StringBuilder stack = new StringBuilder();
        for (char c : s.toCharArray()) {
            int top = stack.length() - 1;
            if (top >= 0 && Math.abs(stack.charAt(top) - c) == 'a' - 'A') {
                stack.deleteCharAt(top); // the same letter in the other case: they cancel
            } else {
                stack.append(c);
            }
        }
        return stack.toString();
    }
}
