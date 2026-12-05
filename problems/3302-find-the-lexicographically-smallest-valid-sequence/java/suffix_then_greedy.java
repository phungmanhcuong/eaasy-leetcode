class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int[] tail = new int[n + 1]; // tail[i]: how many of word2's last letters fit, exactly, into word1[i..]
        for (int i = n - 1, j = m - 1; i >= 0; i--) {
            if (j >= 0 && word1.charAt(i) == word2.charAt(j)) {
                j--;
            }
            tail[i] = m - 1 - j;
        }
        int[] res = new int[m];
        int j = 0;
        boolean usedMismatch = false;
        for (int i = 0; i < n && j < m; i++) {
            if (word1.charAt(i) == word2.charAt(j)) {
                res[j++] = i; // a match: take the earliest index
            } else if (!usedMismatch && tail[i + 1] >= m - j - 1) {
                res[j++] = i; // spend the one mismatch: the rest still fits exactly
                usedMismatch = true;
            }
        }
        return j == m ? res : new int[0];
    }
}
