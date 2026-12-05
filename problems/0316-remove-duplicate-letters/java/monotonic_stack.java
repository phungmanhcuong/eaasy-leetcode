class Solution {
    public String removeDuplicateLetters(String s) {
        int[] last = new int[26]; // last index of each letter
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        boolean[] used = new boolean[26]; // is the letter in the result so far?
        StringBuilder stack = new StringBuilder(); // the result so far, used as a stack
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (used[c - 'a']) {
                continue; // its position in the result is already settled
            }
            // a larger letter on top that occurs again later is better placed after c
            while (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                if (top <= c || last[top - 'a'] < i) {
                    break;
                }
                used[top - 'a'] = false;
                stack.setLength(stack.length() - 1);
            }
            stack.append(c);
            used[c - 'a'] = true;
        }
        return stack.toString();
    }
}
