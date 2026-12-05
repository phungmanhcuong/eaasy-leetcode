class Solution {
    public int maxProfit(int[] prices) {
        int buy1 = Integer.MIN_VALUE; // best balance after the first purchase
        int sell1 = 0; // best profit after the first sale
        int buy2 = Integer.MIN_VALUE; // best balance after the second purchase
        int sell2 = 0; // best profit after the second sale
        for (int price : prices) {
            buy1 = Math.max(buy1, -price);
            sell1 = Math.max(sell1, buy1 + price);
            buy2 = Math.max(buy2, sell1 - price);
            sell2 = Math.max(sell2, buy2 + price);
        }
        return sell2; // includes the cases of one or no trade
    }
}
