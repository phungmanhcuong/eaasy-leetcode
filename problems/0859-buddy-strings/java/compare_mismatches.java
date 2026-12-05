class Solution {
    public boolean buddyStrings(String s, String goal) {
        if (s.length() != goal.length()) {
            return false;
        }
        if (s.equals(goal)) {
            // the swap must leave the string unchanged: two equal letters are needed
            boolean[] seen = new boolean[26];
            for (char c : s.toCharArray()) {
                if (seen[c - 'a']) {
                    return true;
                }
                seen[c - 'a'] = true;
            }
            return false;
        }
        int first = -1;
        int second = -1;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != goal.charAt(i)) {
                if (first < 0) {
                    first = i;
                } else if (second < 0) {
                    second = i;
                } else {
                    return false; // a third mismatch
                }
            }
        }
        // exactly two mismatches, and swapping them makes both positions right
        return second >= 0 && s.charAt(first) == goal.charAt(second) && s.charAt(second) == goal.charAt(first);
    }
}
