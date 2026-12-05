class Solution {
    public long maxProfit(int[] prices, int[] strategy, int k) {
        int n = prices.length;
        long[] gain = new long[n + 1]; // prefix sums of strategy * price
        long[] price = new long[n + 1]; // prefix sums of price
        for (int i = 0; i < n; i++) {
            gain[i + 1] = gain[i] + (long) strategy[i] * prices[i];
            price[i + 1] = price[i] + prices[i];
        }
        long base = gain[n];
        long best = base; // changing nothing is allowed
        for (int l = 0; l + k <= n; l++) {
            int r = l + k; // window l .. r-1
            long removed = gain[r] - gain[l]; // its old profit
            long added = price[r] - price[l + k / 2]; // second half now sells
            best = Math.max(best, base - removed + added);
        }
        return best;
    }
}
