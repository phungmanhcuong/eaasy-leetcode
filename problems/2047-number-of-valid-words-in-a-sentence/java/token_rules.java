class Solution {
    public int countValidWords(String sentence) {
        int count = 0;
        for (String t : sentence.trim().split("\\s+")) {
            if (!t.isEmpty() && valid(t)) {
                count++;
            }
        }
        return count;
    }

    private boolean valid(String t) {
        int hyphens = 0;
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (Character.isDigit(c)) {
                return false;
            }
            if (c == '-') {
                hyphens++;
                if (hyphens > 1 || i == 0 || i == t.length() - 1
                        || !Character.isLetter(t.charAt(i - 1)) || !Character.isLetter(t.charAt(i + 1))) {
                    return false; // one hyphen at most, with letters on both sides
                }
            }
            if ((c == '!' || c == '.' || c == ',') && i != t.length() - 1) {
                return false; // punctuation only at the very end
            }
        }
        return true;
    }
}
