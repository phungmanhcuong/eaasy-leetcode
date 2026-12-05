class Solution {
    public boolean checkPartitioning(String s) {
        int n = s.length();
        boolean[][] pal = new boolean[n][n]; // pal[i][j]: s[i..j] reads the same both ways
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                pal[i][j] = s.charAt(i) == s.charAt(j) && (j - i < 2 || pal[i + 1][j - 1]);
            }
        }
        for (int a = 0; a < n - 2; a++) { // first piece s[0..a]
            if (!pal[0][a]) {
                continue;
            }
            for (int b = a + 1; b < n - 1; b++) { // middle piece s[a+1..b], last piece s[b+1..]
                if (pal[a + 1][b] && pal[b + 1][n - 1]) {
                    return true;
                }
            }
        }
        return false;
    }
}
