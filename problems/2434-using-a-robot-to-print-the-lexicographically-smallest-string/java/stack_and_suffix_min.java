class Solution {
    public String robotWithString(String s) {
        int n = s.length();
        char[] minAfter = new char[n + 1]; // the smallest letter in s[i:]
        minAfter[n] = (char) ('z' + 1);
        for (int i = n - 1; i >= 0; i--) {
            minAfter[i] = (char) Math.min(s.charAt(i), minAfter[i + 1]);
        }
        StringBuilder stack = new StringBuilder(); // the robot's string t
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            stack.append(s.charAt(i));
            while (stack.length() > 0 && stack.charAt(stack.length() - 1) <= minAfter[i + 1]) {
                out.append(stack.charAt(stack.length() - 1)); // nothing smaller can come later
                stack.setLength(stack.length() - 1);
            }
        }
        return out.toString();
    }
}
