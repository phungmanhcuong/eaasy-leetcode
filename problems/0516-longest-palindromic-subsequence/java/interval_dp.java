class Solution {
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        // best[j]: for the current left end i, the longest palindromic subsequence inside s[i..j]
        int[] best = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            int inner = 0; // the value for s[i+1..j-1], kept from the previous row
            best[i] = 1;
            for (int j = i + 1; j < n; j++) {
                int below = best[j]; // the value for s[i+1..j], before it is overwritten
                if (s.charAt(i) == s.charAt(j)) {
                    best[j] = inner + 2; // both ends join the palindrome
                } else {
                    best[j] = Math.max(below, best[j - 1]); // drop the left end or the right end
                }
                inner = below;
            }
        }
        return best[n - 1];
    }
}
