class Solution {
    private String s;

    public int almostPalindromic(String s) {
        this.s = s;
        int n = s.length();
        int best = 0;
        for (int c = 0; c < 2 * n - 1; c++) { // centers on letters and between letters
            int[] p = expand(c / 2, (c + 1) / 2);
            int l = p[0];
            int r = p[1];
            if (r - l - 1 >= 2) {
                best = Math.max(best, r - l - 1); // a palindrome: drop a middle letter
            }
            if (l >= 0) {
                int[] q = expand(l - 1, r); // skip s[l]
                best = Math.max(best, q[1] - q[0] - 1);
            }
            if (r < n) {
                int[] q = expand(l, r + 1); // skip s[r]
                best = Math.max(best, q[1] - q[0] - 1);
            }
        }
        return best;
    }

    /** Grow outwards while the ends match; returns the first pair that failed (or went past the ends). */
    private int[] expand(int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return new int[] {l, r};
    }
}
