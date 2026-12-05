class Solution {
    public String minRemoveToMakeValid(String s) {
        char[] chars = s.toCharArray();
        Deque<Integer> open = new ArrayDeque<>(); // indices of '(' not matched yet
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '(') {
                open.push(i);
            } else if (chars[i] == ')') {
                if (open.isEmpty()) {
                    chars[i] = '*'; // nothing to close: remove it
                } else {
                    open.pop();
                }
            }
        }
        while (!open.isEmpty()) {
            chars[open.pop()] = '*'; // opened but never closed: remove it
        }
        StringBuilder sb = new StringBuilder();
        for (char c : chars) {
            if (c != '*') {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
