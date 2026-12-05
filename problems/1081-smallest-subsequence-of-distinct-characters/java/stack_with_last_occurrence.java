class Solution {
    public String smallestSubsequence(String s) {
        int[] last = new int[26]; // last index of every letter
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        boolean[] onStack = new boolean[26];
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (onStack[c - 'a']) {
                continue; // already placed, and earlier is better
            }
            while (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                if (top > c && last[top - 'a'] > i) { // a larger letter that can still be taken later
                    onStack[top - 'a'] = false;
                    stack.deleteCharAt(stack.length() - 1);
                } else {
                    break;
                }
            }
            stack.append(c);
            onStack[c - 'a'] = true;
        }
        return stack.toString();
    }
}
