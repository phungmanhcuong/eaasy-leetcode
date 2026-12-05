class Solution {
    public int longestSemiRepetitiveSubstring(String s) {
        int left = 0;
        int lastPair = -1; // the right index of the latest equal neighbour pair inside the window
        int best = 1;
        for (int right = 1; right < s.length(); right++) {
            if (s.charAt(right) == s.charAt(right - 1)) {
                if (lastPair != -1) {
                    left = lastPair; // a second pair: drop everything up to the first one's left digit
                }
                lastPair = right;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
