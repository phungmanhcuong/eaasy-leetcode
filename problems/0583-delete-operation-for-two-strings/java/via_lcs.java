class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[] row = new int[n + 1]; // LCS of the processed prefix of word1 with every prefix of word2
        for (int i = 1; i <= m; i++) {
            int diag = 0; // value from the previous row, one column to the left
            for (int j = 1; j <= n; j++) {
                int above = row[j];
                row[j] = word1.charAt(i - 1) == word2.charAt(j - 1) ? diag + 1 : Math.max(above, row[j - 1]);
                diag = above;
            }
        }
        return m + n - 2 * row[n]; // everything outside the common subsequence is deleted
    }
}
