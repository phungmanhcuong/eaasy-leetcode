class Solution {
    public NestedInteger deserialize(String s) {
        if (s.charAt(0) != '[') {
            return new NestedInteger(Integer.parseInt(s)); // a bare integer
        }
        Deque<NestedInteger> open = new ArrayDeque<>(); // the enclosing lists, innermost on top
        NestedInteger cur = null; // the list being filled
        int start = 0; // where the current number began
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '[') {
                if (cur != null) {
                    open.push(cur);
                }
                cur = new NestedInteger();
                start = i + 1;
            } else if (c == ',' || c == ']') {
                if (i > start) { // a number ends here (not directly after ']' or '[')
                    cur.add(new NestedInteger(Integer.parseInt(s.substring(start, i))));
                }
                start = i + 1;
                if (c == ']' && !open.isEmpty()) {
                    NestedInteger outer = open.pop();
                    outer.add(cur); // the finished list becomes an element of the enclosing one
                    cur = outer;
                }
            }
        }
        return cur;
    }
}
