class Solution {
    public int maxProfit(int[] prices, int fee) {
        int profit = 0;
        int buy = prices[0] + fee; // the price that a sale must exceed to make money
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] + fee < buy) {
                buy = prices[i] + fee; // a cheaper entry point
            } else if (prices[i] > buy) {
                profit += prices[i] - buy; // sell here ...
                buy = prices[i]; // ... but a later higher price extends the same trade without a new fee
            }
        }
        return profit;
    }
}
