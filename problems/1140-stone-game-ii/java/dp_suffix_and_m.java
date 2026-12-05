class Solution {
    private int[] suffix;
    private int[][] memo;
    private int n;

    public int stoneGameII(int[] piles) {
        n = piles.length;
        suffix = new int[n + 1]; // suffix[i]: stones in piles[i..]
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + piles[i];
        }
        memo = new int[n][n + 1];
        return best(0, 1);
    }

    /** Most stones the player to move can collect from piles[i..] when the current limit parameter is m. */
    private int best(int i, int m) {
        if (i >= n) {
            return 0;
        }
        if (i + 2 * m >= n) {
            return suffix[i]; // everything that is left can be taken at once
        }
        if (memo[i][m] != 0) {
            return memo[i][m];
        }
        int opponent = Integer.MAX_VALUE;
        for (int x = 1; x <= 2 * m; x++) {
            opponent = Math.min(opponent, best(i + x, Math.max(m, x))); // leave the opponent as little as possible
        }
        memo[i][m] = suffix[i] - opponent;
        return memo[i][m];
    }
}
