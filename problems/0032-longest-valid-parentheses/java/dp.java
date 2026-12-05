class Solution {
    public int longestValidParentheses(String s) {
        int n = s.length();
        int[] len = new int[n]; // len[i]: length of the longest valid part that ends exactly at i
        int best = 0;
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) != ')') {
                continue; // nothing valid ends with an opener
            }
            int partner = i - len[i - 1] - 1; // where the "(" for this ")" would have to be
            if (partner >= 0 && s.charAt(partner) == '(') {
                // inner part + the new pair + the valid part that ends just before the partner
                len[i] = len[i - 1] + 2 + (partner > 0 ? len[partner - 1] : 0);
                best = Math.max(best, len[i]);
            }
        }
        return best;
    }
}
