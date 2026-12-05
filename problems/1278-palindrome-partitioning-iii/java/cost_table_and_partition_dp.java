class Solution {
    public int palindromePartition(String s, int k) {
        int n = s.length();
        int[][] cost = new int[n][n]; // cost[i][j]: changes that turn s[i..j] into a palindrome
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;
                cost[i][j] = (len > 2 ? cost[i + 1][j - 1] : 0) + (s.charAt(i) != s.charAt(j) ? 1 : 0);
            }
        }
        final int inf = 1_000_000;
        int[][] best = new int[k + 1][n + 1]; // best[p][i]: fewest changes to cut s[0..i) into p palindromes
        for (int[] row : best) {
            Arrays.fill(row, inf);
        }
        best[0][0] = 0;
        for (int p = 1; p <= k; p++) {
            for (int i = p; i <= n; i++) {
                for (int j = p - 1; j < i; j++) { // the last part is s[j..i)
                    best[p][i] = Math.min(best[p][i], best[p - 1][j] + cost[j][i - 1]);
                }
            }
        }
        return best[k][n];
    }
}
