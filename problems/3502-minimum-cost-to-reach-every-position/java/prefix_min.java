class Solution {
    public int[] minCosts(int[] cost) {
        int[] res = new int[cost.length];
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < cost.length; i++) {
            best = Math.min(best, cost[i]); // the cheapest person at or before i
            res[i] = best;
        }
        return res;
    }
}
