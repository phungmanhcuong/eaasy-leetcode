class Solution {
    public int longestBalanced(String s) {
        int n = s.length();
        int best = 0;
        for (int i = 0; i < n; i++) {
            int[] count = new int[26];
            int distinct = 0;
            int top = 0;
            for (int j = i; j < n; j++) {
                int c = s.charAt(j) - 'a';
                if (count[c]++ == 0) {
                    distinct++;
                }
                top = Math.max(top, count[c]);
                if (top * distinct == j - i + 1) { // every letter appears top times
                    best = Math.max(best, j - i + 1);
                }
            }
        }
        return best;
    }
}
