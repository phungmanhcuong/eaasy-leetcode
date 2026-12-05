class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        final int inf = Integer.MAX_VALUE / 2;
        int[] cost = new int[n]; // cheapest price using at most `round` flights
        Arrays.fill(cost, inf);
        cost[src] = 0;
        for (int round = 0; round <= k; round++) { // k stops = k + 1 flights
            int[] next = cost.clone(); // relax from the previous round only: one more flight, not several
            for (int[] f : flights) {
                if (cost[f[0]] + f[2] < next[f[1]]) {
                    next[f[1]] = cost[f[0]] + f[2];
                }
            }
            cost = next;
        }
        return cost[dst] >= inf ? -1 : cost[dst];
    }
}
