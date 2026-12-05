class Solution {
    public int minInsertions(String s) {
        int n = s.length();
        int[][] need = new int[n][n]; // need[i][j]: insertions to make s[i..j] a palindrome
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    need[i][j] = len > 2 ? need[i + 1][j - 1] : 0; // the ends already match
                } else {
                    need[i][j] = 1 + Math.min(need[i + 1][j], need[i][j - 1]); // add a copy of one end
                }
            }
        }
        return n == 0 ? 0 : need[0][n - 1];
    }
}
