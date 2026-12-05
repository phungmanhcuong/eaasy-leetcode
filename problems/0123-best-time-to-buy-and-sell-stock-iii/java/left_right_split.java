class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] after = new int[n + 1]; // after[i]: best single trade within prices[i..]
        int highest = 0;
        for (int i = n - 1; i >= 0; i--) {
            highest = Math.max(highest, prices[i]);
            after[i] = Math.max(after[i + 1], highest - prices[i]); // buy on day i, sell at the highest later price
        }
        int best = 0;
        int lowest = Integer.MAX_VALUE;
        int before = 0; // best single trade within prices[0..i]
        for (int i = 0; i < n; i++) {
            lowest = Math.min(lowest, prices[i]);
            before = Math.max(before, prices[i] - lowest);
            best = Math.max(best, before + after[i]); // first trade ends by day i, second starts on day i or later
        }
        return best;
    }
}
