class Solution {
    public long maximumProfit(int[] prices, int k) {
        final long none = Long.MIN_VALUE / 4;
        long[] free = new long[k + 1]; // free[j]: holding nothing, j trades finished
        long[] buy = new long[k + 1]; // holding a bought share
        long[] shortSold = new long[k + 1]; // owing a share that was sold short
        Arrays.fill(free, none);
        Arrays.fill(buy, none);
        Arrays.fill(shortSold, none);
        free[0] = 0;
        for (int p : prices) {
            long[] nf = free.clone();
            long[] nb = buy.clone();
            long[] ns = shortSold.clone();
            for (int j = 0; j <= k; j++) {
                if (free[j] == none) {
                    continue;
                }
                if (j < k) {
                    nb[j] = Math.max(nb[j], free[j] - p); // start a normal trade
                    ns[j] = Math.max(ns[j], free[j] + p); // start a short trade
                }
            }
            for (int j = 0; j < k; j++) {
                if (buy[j] != none) {
                    nf[j + 1] = Math.max(nf[j + 1], buy[j] + p); // sell: trade done
                }
                if (shortSold[j] != none) {
                    nf[j + 1] = Math.max(nf[j + 1], shortSold[j] - p); // buy back: trade done
                }
            }
            free = nf;
            buy = nb;
            shortSold = ns;
        }
        long best = 0;
        for (long v : free) {
            best = Math.max(best, v);
        }
        return best;
    }
}
