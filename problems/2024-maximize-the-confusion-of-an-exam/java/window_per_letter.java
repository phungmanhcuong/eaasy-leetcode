class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        return Math.max(longest(answerKey, k, 'T'), longest(answerKey, k, 'F'));
    }

    /** Longest window with at most k letters different from `keep`. */
    private int longest(String s, int k, char keep) {
        int left = 0;
        int other = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            if (s.charAt(right) != keep) {
                other++;
            }
            while (other > k) {
                if (s.charAt(left++) != keep) {
                    other--;
                }
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
