class Solution {
    public int mergeStones(int[] stones, int k) {
        int n = stones.length;
        if ((n - 1) % (k - 1) != 0) {
            return -1; // every merge removes k - 1 piles: n - 1 must be a multiple of k - 1
        }
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }
        // cost[i][j]: cheapest way to merge stones[i..j] down to (j - i) % (k - 1) + 1 piles (as few as possible)
        int[][] cost = new int[n][n];
        for (int len = k; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;
                int best = Integer.MAX_VALUE;
                for (int mid = i; mid < j; mid += k - 1) { // the left part [i..mid] collapses to exactly one pile
                    best = Math.min(best, cost[i][mid] + cost[mid + 1][j]);
                }
                if ((len - 1) % (k - 1) == 0) {
                    best += prefix[j + 1] - prefix[i]; // k piles remain: the final merge costs the whole sum
                }
                cost[i][j] = best;
            }
        }
        return cost[0][n - 1];
    }
}
