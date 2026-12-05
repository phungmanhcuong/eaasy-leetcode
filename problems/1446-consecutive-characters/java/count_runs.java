class Solution {
    public int maxPower(String s) {
        int best = 1;
        int run = 1;
        for (int i = 1; i < s.length(); i++) {
            run = s.charAt(i) == s.charAt(i - 1) ? run + 1 : 1; // continue the run or start a new one
            best = Math.max(best, run);
        }
        return best;
    }
}
