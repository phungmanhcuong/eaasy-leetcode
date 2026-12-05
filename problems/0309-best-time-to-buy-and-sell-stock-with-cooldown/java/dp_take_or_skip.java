class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] best = new int[n + 2]; // best[i]: best profit using days i.. while free to buy on day i
        for (int i = n - 1; i >= 0; i--) {
            best[i] = best[i + 1]; // do nothing on day i
            for (int j = i + 1; j < n; j++) { // buy on day i, sell on day j, be free again on day j + 2
                best[i] = Math.max(best[i], prices[j] - prices[i] + best[j + 2]);
            }
        }
        return best[0];
    }
}
