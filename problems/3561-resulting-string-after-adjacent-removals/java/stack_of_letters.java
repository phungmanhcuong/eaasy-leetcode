class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (char c : s.toCharArray()) {
            int len = stack.length();
            if (len > 0) {
                int d = Math.abs(stack.charAt(len - 1) - c);
                if (d == 1 || d == 25) { // neighbours in the alphabet, 'a' and 'z' too
                    stack.deleteCharAt(len - 1);
                    continue;
                }
            }
            stack.append(c);
        }
        return stack.toString();
    }
}
