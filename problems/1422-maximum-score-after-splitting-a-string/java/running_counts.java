class Solution {
    public int maxScore(String s) {
        int ones = 0;
        for (char c : s.toCharArray()) {
            ones += c - '0'; // all ones start on the right
        }
        int zeros = 0;
        int best = 0;
        for (int i = 0; i < s.length() - 1; i++) { // the split is after index i; both parts non-empty
            if (s.charAt(i) == '0') {
                zeros++;
            } else {
                ones--;
            }
            best = Math.max(best, zeros + ones);
        }
        return best;
    }
}
