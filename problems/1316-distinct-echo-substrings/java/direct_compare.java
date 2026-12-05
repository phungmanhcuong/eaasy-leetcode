class Solution {
    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        Set<String> found = new HashSet<>();
        for (int half = 1; 2 * half <= n; half++) {
            for (int i = 0; i + 2 * half <= n; i++) {
                if (text.regionMatches(i, text, i + half, half)) { // the two halves are equal
                    found.add(text.substring(i, i + 2 * half));
                }
            }
        }
        return found.size();
    }
}
