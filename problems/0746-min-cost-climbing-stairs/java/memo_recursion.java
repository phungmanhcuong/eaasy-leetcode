class Solution {
    private int[] cost;
    private Integer[] memo;

    public int minCostClimbingStairs(int[] cost) {
        this.cost = cost;
        memo = new Integer[cost.length];
        return Math.min(from(0), from(1)); // the climb may start on step 0 or step 1
    }

    /** Cheapest total to reach the top when standing on step i (its cost still to be paid). */
    private int from(int i) {
        if (i >= cost.length) {
            return 0; // already at the top
        }
        if (memo[i] == null) {
            memo[i] = cost[i] + Math.min(from(i + 1), from(i + 2));
        }
        return memo[i];
    }
}
