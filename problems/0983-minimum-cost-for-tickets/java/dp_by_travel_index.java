class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        int n = days.length;
        int[] cost = new int[n + 1]; // cost[i]: cheapest way to cover the first i travel days
        int week = 0; // first travel index covered by a 7-day pass that ends on the current day
        int month = 0;
        for (int i = 0; i < n; i++) {
            while (days[week] <= days[i] - 7) {
                week++;
            }
            while (days[month] <= days[i] - 30) {
                month++;
            }
            cost[i + 1] = Math.min(cost[i] + costs[0], Math.min(cost[week] + costs[1], cost[month] + costs[2]));
        }
        return cost[n];
    }
}
