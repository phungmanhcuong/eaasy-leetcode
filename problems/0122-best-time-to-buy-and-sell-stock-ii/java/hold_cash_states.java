class Solution {
    public int maxProfit(int[] prices) {
        int cash = 0; // best profit so far while holding no share
        int hold = Integer.MIN_VALUE; // best profit so far while holding one share
        for (int price : prices) {
            int prevCash = cash;
            cash = Math.max(cash, hold == Integer.MIN_VALUE ? Integer.MIN_VALUE : hold + price); // sell today
            hold = Math.max(hold, prevCash - price); // buy today
        }
        return cash;
    }
}
