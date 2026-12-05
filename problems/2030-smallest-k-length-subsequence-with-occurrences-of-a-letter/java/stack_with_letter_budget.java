class Solution {
    public String smallestSubsequence(String s, int k, char letter, int repetition) {
        int n = s.length();
        int letterLeft = 0; // copies of `letter` from the current position on
        for (char c : s.toCharArray()) {
            if (c == letter) {
                letterLeft++;
            }
        }
        StringBuilder stack = new StringBuilder();
        int letterIn = 0; // copies of `letter` in the stack
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            while (stack.length() > 0 && stack.charAt(stack.length() - 1) > c
                    && stack.length() - 1 + (n - i) >= k) { // still enough characters to reach length k
                char top = stack.charAt(stack.length() - 1);
                if (top == letter && letterIn - 1 + letterLeft < repetition) {
                    break; // dropping it would leave too few copies of `letter`
                }
                stack.setLength(stack.length() - 1);
                if (top == letter) {
                    letterIn--;
                }
            }
            if (stack.length() < k) {
                if (c == letter) {
                    stack.append(c);
                    letterIn++;
                } else if (k - stack.length() > repetition - letterIn) { // keep room for the needed copies
                    stack.append(c);
                }
            }
            if (c == letter) {
                letterLeft--;
            }
        }
        return stack.toString();
    }
}
