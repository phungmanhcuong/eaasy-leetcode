class Solution {
    public int maxProfit(int[] prices) {
        int best = 0;
        int cur = 0; // best profit of a trade that sells today
        for (int i = 1; i < prices.length; i++) {
            cur = Math.max(cur, 0) + prices[i] - prices[i - 1]; // keep holding, or buy yesterday
            best = Math.max(best, cur);
        }
        return best;
    }
}
