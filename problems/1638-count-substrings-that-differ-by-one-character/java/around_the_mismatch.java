class Solution {
    public int countSubstrings(String s, String t) {
        int m = s.length();
        int n = t.length();
        int[][] left = new int[m + 1][n + 1]; // left[i][j]: equal letters running back from s[i-1], t[j-1]
        int[][] right = new int[m + 2][n + 2]; // right[i][j]: equal letters running forward from s[i], t[j]
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                left[i][j] = s.charAt(i - 1) == t.charAt(j - 1) ? left[i - 1][j - 1] + 1 : 0;
            }
        }
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                right[i][j] = s.charAt(i) == t.charAt(j) ? right[i + 1][j + 1] + 1 : 0;
            }
        }
        int total = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (s.charAt(i) != t.charAt(j)) {
                    // extend 0..left[i][j] letters to the left and 0..right[i+1][j+1] to the right
                    total += (left[i][j] + 1) * (right[i + 1][j + 1] + 1);
                }
            }
        }
        return total;
    }
}
