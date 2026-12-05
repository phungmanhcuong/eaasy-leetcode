class Solution {
    public int longestBeautifulSubstring(String word) {
        int best = 0;
        int length = 1; // length of the current run that never goes backwards
        int kinds = 1; // different vowels in the current run
        for (int i = 1; i < word.length(); i++) {
            char prev = word.charAt(i - 1);
            char c = word.charAt(i);
            if (c < prev) { // went backwards in a < e < i < o < u: start a new run here
                length = 1;
                kinds = 1;
            } else {
                length++;
                if (c > prev) {
                    kinds++; // moved on to the next vowel
                }
            }
            if (kinds == 5) {
                best = Math.max(best, length);
            }
        }
        return best;
    }
}
