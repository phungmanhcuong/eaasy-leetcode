class Solution {
    public int maxProfit(int[] prices) {
        int hold = Integer.MIN_VALUE; // best balance while holding a share
        int sold = 0; // best profit having sold today (tomorrow is the cooldown day)
        int rest = 0; // best profit while free to buy
        for (int price : prices) {
            int prevSold = sold;
            sold = hold == Integer.MIN_VALUE ? Integer.MIN_VALUE : hold + price; // sell today
            hold = Math.max(hold, rest - price); // keep holding, or buy today (only from "rest")
            rest = Math.max(rest, prevSold); // stay free, or the cooldown after yesterday's sale ends
        }
        return Math.max(sold, rest);
    }
}
