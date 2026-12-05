class Solution {
    public String answerString(String word, int numFriends) {
        if (numFriends == 1) {
            return word; // the only split is the whole word
        }
        int n = word.length();
        int longest = n - numFriends + 1; // the other friends need one letter each
        String best = "";
        for (int i = 0; i < n; i++) {
            String piece = word.substring(i, Math.min(n, i + longest)); // longer is never worse
            if (piece.compareTo(best) > 0) {
                best = piece;
            }
        }
        return best;
    }
}
