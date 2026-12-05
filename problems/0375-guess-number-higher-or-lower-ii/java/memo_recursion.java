class Solution {
    private int[][] memo;

    public int getMoneyAmount(int n) {
        memo = new int[n + 2][n + 2];
        return cost(1, n);
    }

    /** Money that guarantees a win when the number is known to be in lo..hi. */
    private int cost(int lo, int hi) {
        if (lo >= hi) {
            return 0; // zero or one candidate: no wrong guess can happen
        }
        if (memo[lo][hi] != 0) {
            return memo[lo][hi];
        }
        int best = Integer.MAX_VALUE;
        for (int guess = lo; guess <= hi; guess++) {
            best = Math.min(best, guess + Math.max(cost(lo, guess - 1), cost(guess + 1, hi)));
        }
        memo[lo][hi] = best;
        return best;
    }
}
