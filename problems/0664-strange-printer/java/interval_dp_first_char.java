class Solution {
    public int strangePrinter(String s) {
        int n = s.length();
        int[][] turns = new int[n + 1][n + 1]; // turns[i][j]: fewest turns for s[i..j]; 0 for an empty range
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                int best = 1 + (i + 1 <= j ? turns[i + 1][j] : 0); // s[i] gets a turn of its own
                for (int k = i + 1; k <= j; k++) {
                    if (s.charAt(k) == s.charAt(i)) {
                        // the turn that prints s[k] is stretched back to i: s[i] is free
                        int inside = i + 1 <= k - 1 ? turns[i + 1][k - 1] : 0;
                        best = Math.min(best, inside + turns[k][j]);
                    }
                }
                turns[i][j] = best;
            }
        }
        return turns[0][n - 1];
    }
}
