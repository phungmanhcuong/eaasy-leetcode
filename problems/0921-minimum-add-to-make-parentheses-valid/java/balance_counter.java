class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0; // '(' still waiting for a partner
        int added = 0; // '(' that must be inserted for unmatched ')'
        for (char c : s.toCharArray()) {
            if (c == '(') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                added++;
            }
        }
        return added + open; // every '(' left over needs a ')'
    }
}
