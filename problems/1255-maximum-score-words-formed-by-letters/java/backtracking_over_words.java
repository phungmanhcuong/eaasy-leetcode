class Solution {
    private String[] words;
    private int[] score;
    private int[] left = new int[26]; // letters still available

    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        this.words = words;
        this.score = score;
        for (char c : letters) {
            left[c - 'a']++;
        }
        return best(0);
    }

    /** Best score obtainable from words[i..] with the letters still available. */
    private int best(int i) {
        if (i == words.length) {
            return 0;
        }
        int result = best(i + 1); // skip word i
        int gain = 0;
        boolean fits = true;
        for (char c : words[i].toCharArray()) { // try to take word i
            left[c - 'a']--;
            gain += score[c - 'a'];
            if (left[c - 'a'] < 0) {
                fits = false;
            }
        }
        if (fits) {
            result = Math.max(result, gain + best(i + 1));
        }
        for (char c : words[i].toCharArray()) {
            left[c - 'a']++; // give the letters back
        }
        return result;
    }
}
