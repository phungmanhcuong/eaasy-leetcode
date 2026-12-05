class Solution {
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        String t = new StringBuilder(s).reverse().toString();
        int[] row = new int[n + 1]; // LCS of the processed prefix of s with every prefix of t
        for (int i = 1; i <= n; i++) {
            int diag = 0; // value from the previous row, one column to the left
            for (int j = 1; j <= n; j++) {
                int above = row[j];
                row[j] = s.charAt(i - 1) == t.charAt(j - 1) ? diag + 1 : Math.max(above, row[j - 1]);
                diag = above;
            }
        }
        return row[n];
    }
}
