class Solution {
    public int rearrangeSticks(int n, int k) {
        final long mod = 1_000_000_007;
        long[] ways = new long[k + 1]; // ways[j]: arrangements of the sticks so far with j visible
        ways[0] = 1; // zero sticks: one empty arrangement
        for (int m = 1; m <= n; m++) { // add sticks so that the new one is the shortest
            for (int j = Math.min(m, k); j >= 1; j--) {
                // the new shortest stick in front: visible; behind any of the m - 1 others: hidden
                ways[j] = (ways[j - 1] + (m - 1) * ways[j]) % mod;
            }
            ways[0] = 0; // with at least one stick, something is always visible
        }
        return (int) ways[k];
    }
}
