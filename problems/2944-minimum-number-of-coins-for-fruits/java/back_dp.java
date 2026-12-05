class Solution {
    public int minimumCoins(int[] prices) {
        int n = prices.length;
        int[] cost = new int[n + 2]; // cost[i]: buy fruit i (1-based) and get all fruits from i on
        for (int i = n; i >= 1; i--) {
            int next = Integer.MAX_VALUE;
            if (2 * i >= n) {
                next = 0; // the free fruits reach the end
            } else {
                for (int j = i + 1; j <= 2 * i + 1; j++) { // the next fruit we pay for
                    next = Math.min(next, cost[j]);
                }
            }
            cost[i] = prices[i - 1] + next;
        }
        return cost[1]; // the first fruit is never free
    }
}
