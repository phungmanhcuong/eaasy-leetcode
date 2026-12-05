class Solution {
    public String clearDigits(String s) {
        StringBuilder stack = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                stack.setLength(stack.length() - 1); // remove the closest letter to the left
            } else {
                stack.append(c);
            }
        }
        return stack.toString();
    }
}
