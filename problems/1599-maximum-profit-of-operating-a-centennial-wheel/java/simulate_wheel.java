class Solution {
    public int minOperationsMaxProfit(int[] customers, int boardingCost, int runningCost) {
        int waiting = 0;
        int profit = 0;
        int bestProfit = 0;
        int bestRotation = -1;
        int rotation = 0;
        while (rotation < customers.length || waiting > 0) {
            if (rotation < customers.length) {
                waiting += customers[rotation]; // new arrivals before this rotation
            }
            int board = Math.min(4, waiting);
            waiting -= board;
            profit += board * boardingCost - runningCost;
            rotation++;
            if (profit > bestProfit) { // strictly better: the earliest best rotation is kept
                bestProfit = profit;
                bestRotation = rotation;
            }
        }
        return bestRotation;
    }
}
