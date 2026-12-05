class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
        Map<String, Integer> seen = new HashMap<>();
        int[] letters = new int[26];
        int distinct = 0;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (letters[s.charAt(i) - 'a']++ == 0) {
                distinct++;
            }
            if (i >= minSize && --letters[s.charAt(i - minSize) - 'a'] == 0) {
                distinct--; // the letter that left the window
            }
            if (i >= minSize - 1 && distinct <= maxLetters) {
                String window = s.substring(i - minSize + 1, i + 1);
                best = Math.max(best, seen.merge(window, 1, Integer::sum));
            }
        }
        return best;
    }
}
