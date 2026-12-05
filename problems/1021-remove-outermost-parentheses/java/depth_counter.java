class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder sb = new StringBuilder();
        int depth = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (depth > 0) {
                    sb.append(c); // not the bracket that opens a primitive part
                }
                depth++;
            } else {
                depth--;
                if (depth > 0) {
                    sb.append(c); // not the bracket that closes a primitive part
                }
            }
        }
        return sb.toString();
    }
}
