class Solution {
    public int maxProfit(int[] prices) {
        int lowest = Integer.MAX_VALUE; // cheapest price on any earlier day
        int best = 0;
        for (int price : prices) {
            best = Math.max(best, price - lowest); // sell today, having bought at the cheapest earlier price
            lowest = Math.min(lowest, price);
        }
        return best;
    }
}
