class Solution {
    public int minInsertions(String s) {
        int open = 0; // '(' still waiting for their '))'
        int inserts = 0;
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == '(') {
                open++;
                i++;
                continue;
            }
            // a ')': it must be followed by another ')'
            if (i + 1 < s.length() && s.charAt(i + 1) == ')') {
                i += 2;
            } else {
                inserts++; // add the missing second ')'
                i++;
            }
            if (open > 0) {
                open--;
            } else {
                inserts++; // add a '(' in front of this '))'
            }
        }
        return inserts + 2 * open; // every open '(' left needs '))'
    }
}
