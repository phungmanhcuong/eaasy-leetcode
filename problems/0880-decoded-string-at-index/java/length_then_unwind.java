class Solution {
    public String decodeAtIndex(String s, int k) {
        long size = 0; // length of the decoded string so far
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                size *= c - '0';
            } else {
                size++;
            }
        }
        long pos = k;
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            pos %= size; // inside a repeated block the position only matters modulo the block length
            if (pos == 0 && Character.isLetter(c)) {
                return String.valueOf(c); // the last character of the current decoded prefix
            }
            if (Character.isDigit(c)) {
                size /= c - '0'; // undo the repetition
            } else {
                size--; // undo the appended letter
            }
        }
        return "";
    }
}
