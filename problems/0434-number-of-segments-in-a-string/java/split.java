class Solution {
    public int countSegments(String s) {
        String trimmed = s.trim();
        if (trimmed.isEmpty()) {
            return 0; // "".split(...) would give one empty piece
        }
        return trimmed.split(" +").length; // one or more spaces between segments
    }
}
