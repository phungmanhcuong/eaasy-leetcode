class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[] prev = new int[n]; // best profit with at most t - 1 transactions in days 0..d
        for (int t = 1; t <= k; t++) {
            int[] cur = new int[n]; // the same with at most t transactions
            int bestBuy = prev[0] - prices[0]; // best "profit before buying minus the buying price" so far
            for (int d = 1; d < n; d++) {
                cur[d] = Math.max(cur[d - 1], bestBuy + prices[d]); // rest on day d, or sell on day d
                bestBuy = Math.max(bestBuy, prev[d] - prices[d]); // buying on day d becomes an option
            }
            prev = cur;
        }
        return prev[n - 1];
    }
}
