class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int prev2 = 0; // cheapest cost to stand on step i - 2 (before paying for it)
        int prev1 = 0; // cheapest cost to stand on step i - 1
        for (int i = 2; i <= cost.length; i++) { // i == length is the top, beyond the last step
            int cur = Math.min(prev1 + cost[i - 1], prev2 + cost[i - 2]);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}
