class Solution {
    public int maxProfit(int k, int[] prices) {
        int[] buy = new int[k + 1]; // buy[j]: best balance after the j-th purchase
        int[] sell = new int[k + 1]; // sell[j]: best profit after the j-th sale (sell[0] = 0: nothing done)
        Arrays.fill(buy, Integer.MIN_VALUE / 2);
        for (int price : prices) {
            for (int j = 1; j <= k; j++) {
                buy[j] = Math.max(buy[j], sell[j - 1] - price); // the j-th purchase follows the (j-1)-th sale
                sell[j] = Math.max(sell[j], buy[j] + price);
            }
        }
        return sell[k]; // sell[j] is non-decreasing in j, so fewer transactions are covered
    }
}
