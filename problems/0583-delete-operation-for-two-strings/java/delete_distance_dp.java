class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[] row = new int[n + 1]; // deletions needed to make the processed prefix of word1 equal to each prefix of word2
        for (int j = 0; j <= n; j++) {
            row[j] = j; // empty prefix of word1: delete everything from word2's prefix
        }
        for (int i = 1; i <= m; i++) {
            int diag = row[0];
            row[0] = i; // empty prefix of word2: delete everything from word1's prefix
            for (int j = 1; j <= n; j++) {
                int above = row[j];
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    row[j] = diag; // the last letters match: keep both
                } else {
                    row[j] = 1 + Math.min(above, row[j - 1]); // delete the last letter of one word
                }
                diag = above;
            }
        }
        return row[n];
    }
}
