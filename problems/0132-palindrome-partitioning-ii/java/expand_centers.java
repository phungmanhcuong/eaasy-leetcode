class Solution {
    public int minCut(String s) {
        int n = s.length();
        // cuts[i]: fewest cuts for the first i characters; cuts[0] = -1 so that a whole-prefix palindrome costs 0
        int[] cuts = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            cuts[i] = i - 1; // worst case: every character on its own
        }
        for (int center = 0; center < n; center++) {
            relax(s, center, center, cuts); // odd-length palindromes
            relax(s, center, center + 1, cuts); // even-length palindromes
        }
        return cuts[n];
    }

    private void relax(String s, int lo, int hi, int[] cuts) {
        while (lo >= 0 && hi < s.length() && s.charAt(lo) == s.charAt(hi)) {
            // s[lo..hi] is a palindrome: the prefix ending at hi can be "prefix ending before lo" + this piece
            cuts[hi + 1] = Math.min(cuts[hi + 1], cuts[lo] + 1);
            lo--;
            hi++;
        }
    }
}
