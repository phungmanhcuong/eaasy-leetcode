class Solution {
    public String findTheString(int[][] lcp) {
        int n = lcp.length;
        char[] word = new char[n];
        char next = 'a';
        for (int i = 0; i < n; i++) {
            if (word[i] != 0) {
                continue;
            }
            if (next > 'z') {
                return ""; // needs more than 26 letters
            }
            for (int j = i; j < n; j++) {
                if (word[j] == 0 && lcp[i][j] > 0) {
                    word[j] = next; // shares a first letter with position i
                }
            }
            next++;
        }
        int[][] real = new int[n + 1][n + 1]; // the lcp table of the word we built
        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                real[i][j] = word[i] == word[j] ? real[i + 1][j + 1] + 1 : 0;
                if (real[i][j] != lcp[i][j]) {
                    return ""; // the given table is not possible
                }
            }
        }
        return new String(word);
    }
}
