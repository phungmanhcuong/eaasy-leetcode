class Solution {
    public int minDistance(String word1, String word2) {
        if (word1.length() < word2.length()) {
            return minDistance(word2, word1); // the distance is symmetric: put the shorter word on the row
        }
        int n = word2.length();
        int[] row = new int[n + 1];
        for (int j = 0; j <= n; j++) {
            row[j] = j;
        }
        for (int i = 1; i <= word1.length(); i++) {
            int diagonal = row[0]; // dist[i - 1][j - 1]
            row[0] = i;
            for (int j = 1; j <= n; j++) {
                int above = row[j]; // dist[i - 1][j]
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    row[j] = diagonal;
                } else {
                    row[j] = 1 + Math.min(diagonal, Math.min(above, row[j - 1]));
                }
                diagonal = above;
            }
        }
        return row[n];
    }
}
