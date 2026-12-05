class Solution {
    public int maxProfit(int[] prices, int fee) {
        int cash = 0; // best profit so far while holding no share
        int hold = -prices[0]; // best profit so far while holding one share
        for (int i = 1; i < prices.length; i++) {
            int prevCash = cash;
            cash = Math.max(cash, hold + prices[i] - fee); // sell today (the fee is paid on selling)
            hold = Math.max(hold, prevCash - prices[i]); // buy today
        }
        return cash;
    }
}
