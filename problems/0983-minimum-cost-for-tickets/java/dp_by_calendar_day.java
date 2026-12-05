class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        int last = days[days.length - 1];
        boolean[] travel = new boolean[last + 1];
        for (int d : days) {
            travel[d] = true;
        }
        int[] cost = new int[last + 1]; // cost[d]: cheapest way to cover all travel days up to day d
        for (int d = 1; d <= last; d++) {
            if (!travel[d]) {
                cost[d] = cost[d - 1]; // nothing to pay for today
                continue;
            }
            int best = cost[d - 1] + costs[0]; // a pass that ends today, of each length
            best = Math.min(best, cost[Math.max(0, d - 7)] + costs[1]);
            best = Math.min(best, cost[Math.max(0, d - 30)] + costs[2]);
            cost[d] = best;
        }
        return cost[last];
    }
}
