class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder(); // used as a stack
        for (char c : s.toCharArray()) {
            if (c == '*') {
                sb.setLength(sb.length() - 1); // a star removes the closest letter on its left
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
