class Solution {
    public int minimumWhiteTiles(String floor, int numCarpets, int carpetLen) {
        int n = floor.length();
        int[][] dp = new int[n + 1][numCarpets + 1]; // dp[i][j]: white tiles left in floor[i:] with j carpets
        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j <= numCarpets; j++) {
                dp[i][j] = dp[i + 1][j] + (floor.charAt(i) == '1' ? 1 : 0); // leave tile i uncovered
                if (j > 0) {
                    dp[i][j] = Math.min(dp[i][j], dp[Math.min(n, i + carpetLen)][j - 1]); // a carpet starts at i
                }
            }
        }
        return dp[0][numCarpets];
    }
}
