class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder stack = new StringBuilder(); // the digits kept so far, never decreasing while budget lasts
        for (char c : num.toCharArray()) {
            while (k > 0 && stack.length() > 0 && stack.charAt(stack.length() - 1) > c) {
                stack.setLength(stack.length() - 1); // a larger digit in front of a smaller one: remove it
                k--;
            }
            stack.append(c);
        }
        stack.setLength(stack.length() - k); // unused removals: the digits are non-decreasing, cut the tail
        int start = 0;
        while (start < stack.length() && stack.charAt(start) == '0') {
            start++; // leading zeros
        }
        return start == stack.length() ? "0" : stack.substring(start);
    }
}
