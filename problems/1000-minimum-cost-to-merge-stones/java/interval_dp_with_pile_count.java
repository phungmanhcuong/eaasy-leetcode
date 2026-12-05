class Solution {
    private static final int INF = Integer.MAX_VALUE / 2;
    private int[][][] memo;
    private int[] prefix;
    private int k;

    public int mergeStones(int[] stones, int k) {
        int n = stones.length;
        if ((n - 1) % (k - 1) != 0) {
            return -1;
        }
        this.k = k;
        prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }
        memo = new int[n][n][k + 1];
        for (int[][] plane : memo) {
            for (int[] row : plane) {
                Arrays.fill(row, -1);
            }
        }
        return solve(0, n - 1, 1);
    }

    /** Cheapest way to turn stones[i..j] into exactly `piles` piles (INF if impossible). */
    private int solve(int i, int j, int piles) {
        if (i == j) {
            return piles == 1 ? 0 : INF;
        }
        if (memo[i][j][piles] >= 0) {
            return memo[i][j][piles];
        }
        int res;
        if (piles == 1) {
            int toK = solve(i, j, k); // first reach k piles, then merge them
            res = toK >= INF ? INF : toK + prefix[j + 1] - prefix[i];
        } else {
            res = INF;
            for (int mid = i; mid < j; mid++) { // the first pile is made of [i..mid], the others of the rest
                res = Math.min(res, solve(i, mid, 1) + solve(mid + 1, j, piles - 1));
            }
            res = Math.min(res, INF);
        }
        memo[i][j][piles] = res;
        return res;
    }
}
