class Solution {
    public int longestValidSubstring(String word, List<String> forbidden) {
        Set<String> bad = new HashSet<>(forbidden);
        int best = 0;
        int left = 0;
        for (int right = 0; right < word.length(); right++) {
            for (int start = right; start >= Math.max(left, right - 9); start--) { // endings of length 1..10
                if (bad.contains(word.substring(start, right + 1))) {
                    left = start + 1; // the window must not contain this forbidden piece
                    break;
                }
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
