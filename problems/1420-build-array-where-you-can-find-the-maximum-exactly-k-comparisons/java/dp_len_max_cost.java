class Solution {
    public int numOfArrays(int n, int m, int k) {
        final long mod = 1_000_000_007;
        if (k == 0) {
            return 0;
        }
        long[][] ways = new long[m + 1][k + 1]; // ways[mx][c]: arrays so far with maximum mx and cost c
        for (int mx = 1; mx <= m; mx++) {
            ways[mx][1] = 1; // the first number is always a new maximum
        }
        for (int len = 2; len <= n; len++) {
            long[][] next = new long[m + 1][k + 1];
            for (int c = 1; c <= k; c++) {
                long smallerMaxSum = 0; // sum of ways[j][c - 1] for j < mx
                for (int mx = 1; mx <= m; mx++) {
                    // the new number is at most mx: the maximum and cost stay
                    long stay = ways[mx][c] * mx % mod;
                    // the new number is mx itself and beats an older maximum j < mx: cost grows by 1
                    next[mx][c] = (stay + smallerMaxSum) % mod;
                    smallerMaxSum = (smallerMaxSum + ways[mx][c - 1]) % mod;
                }
            }
            ways = next;
        }
        long total = 0;
        for (int mx = 1; mx <= m; mx++) {
            total = (total + ways[mx][k]) % mod;
        }
        return (int) total;
    }
}
