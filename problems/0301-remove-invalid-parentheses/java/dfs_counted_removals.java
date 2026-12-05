class Solution {
    private final Set<String> res = new HashSet<>();

    public List<String> removeInvalidParentheses(String s) {
        // how many '(' and ')' cannot be matched: exactly these many must be removed
        int extraOpen = 0;
        int extraClose = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                extraOpen++;
            } else if (c == ')') {
                if (extraOpen > 0) {
                    extraOpen--;
                } else {
                    extraClose++;
                }
            }
        }
        build(s, 0, 0, extraOpen, extraClose, new StringBuilder());
        return new ArrayList<>(res);
    }

    /** depth: openers minus closers in the text kept so far. */
    private void build(String s, int pos, int depth, int removeOpen, int removeClose, StringBuilder cur) {
        if (pos == s.length()) {
            if (depth == 0 && removeOpen == 0 && removeClose == 0) {
                res.add(cur.toString());
            }
            return;
        }
        char c = s.charAt(pos);
        int len = cur.length();
        if (c == '(') {
            if (removeOpen > 0) {
                build(s, pos + 1, depth, removeOpen - 1, removeClose, cur); // remove it
            }
            cur.append(c);
            build(s, pos + 1, depth + 1, removeOpen, removeClose, cur); // keep it
        } else if (c == ')') {
            if (removeClose > 0) {
                build(s, pos + 1, depth, removeOpen, removeClose - 1, cur); // remove it
            }
            if (depth > 0) { // keeping a closer is only possible when something is open
                cur.append(c);
                build(s, pos + 1, depth - 1, removeOpen, removeClose, cur);
            }
        } else {
            cur.append(c); // letters are always kept
            build(s, pos + 1, depth, removeOpen, removeClose, cur);
        }
        cur.setLength(len);
    }
}
