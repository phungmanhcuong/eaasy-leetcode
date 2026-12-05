class Solution {
    public int findTheLongestBalancedSubstring(String s) {
        int best = 0;
        int i = 0;
        int n = s.length();
        while (i < n) {
            int zeros = 0;
            while (i < n && s.charAt(i) == '0') {
                zeros++;
                i++;
            }
            int ones = 0;
            while (i < n && s.charAt(i) == '1') {
                ones++;
                i++;
            }
            best = Math.max(best, 2 * Math.min(zeros, ones)); // equal zeros then ones
        }
        return best;
    }
}
