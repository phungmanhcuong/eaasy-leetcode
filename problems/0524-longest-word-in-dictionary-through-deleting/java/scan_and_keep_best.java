class Solution {
    public String findLongestWord(String s, List<String> dictionary) {
        String best = "";
        for (String w : dictionary) {
            // only words that would beat the current best need the subsequence test
            boolean better = w.length() > best.length()
                    || (w.length() == best.length() && w.compareTo(best) < 0);
            if (better && isSubsequence(w, s)) {
                best = w;
            }
        }
        return best;
    }

    /** Is w a subsequence of s? (problem 392) */
    private boolean isSubsequence(String w, String s) {
        int i = 0;
        for (int j = 0; j < s.length() && i < w.length(); j++) {
            if (w.charAt(i) == s.charAt(j)) {
                i++;
            }
        }
        return i == w.length();
    }
}
