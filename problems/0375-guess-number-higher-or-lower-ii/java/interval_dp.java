class Solution {
    public int getMoneyAmount(int n) {
        // cost[lo][hi]: money that guarantees a win when the number is known to be in lo..hi
        int[][] cost = new int[n + 2][n + 2];
        for (int len = 2; len <= n; len++) {
            for (int lo = 1; lo + len - 1 <= n; lo++) {
                int hi = lo + len - 1;
                int best = Integer.MAX_VALUE;
                for (int guess = lo; guess <= hi; guess++) {
                    // pay the guess, then the adversary sends us to the more expensive side
                    int worst = guess + Math.max(cost[lo][guess - 1], cost[guess + 1][hi]);
                    best = Math.min(best, worst);
                }
                cost[lo][hi] = best;
            }
        }
        return cost[1][n];
    }
}
