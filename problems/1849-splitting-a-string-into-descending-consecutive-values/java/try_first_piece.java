class Solution {
    private static final long BIG = 1_000_000_000_000_000_000L; // larger values can never be part of an answer

    public boolean splitString(String s) {
        long first = 0;
        for (int end = 0; end < s.length() - 1; end++) { // the first piece is s[0..end]; at least 2 pieces
            first = first > BIG ? first : first * 10 + (s.charAt(end) - '0');
            if (first <= BIG && rest(s, end + 1, first - 1)) {
                return true;
            }
        }
        return false;
    }

    /** Can s[start..] be cut into want, want - 1, want - 2, ...? */
    private boolean rest(String s, int start, long want) {
        if (start == s.length()) {
            return true;
        }
        if (want < 0) {
            return false;
        }
        long value = 0;
        for (int i = start; i < s.length(); i++) {
            value = value * 10 + (s.charAt(i) - '0');
            if (value > want) {
                return false; // only grows from here
            }
            if (value == want && rest(s, i + 1, want - 1)) {
                return true; // leading zeros may still follow, so keep trying longer pieces otherwise
            }
        }
        return false;
    }
}
