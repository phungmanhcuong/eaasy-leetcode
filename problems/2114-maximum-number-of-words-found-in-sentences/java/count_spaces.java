class Solution {
    public int mostWordsFound(String[] sentences) {
        int best = 0;
        for (String s : sentences) {
            int words = 1; // one more word than spaces
            for (char c : s.toCharArray()) {
                if (c == ' ') {
                    words++;
                }
            }
            best = Math.max(best, words);
        }
        return best;
    }
}
