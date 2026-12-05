class Solution {
    public int paintWalls(int[] cost, int[] time) {
        int n = cost.length;
        long[] best = new long[n + 1]; // best[c]: cheapest paid set covering at least c walls
        Arrays.fill(best, Long.MAX_VALUE / 2);
        best[0] = 0;
        for (int i = 0; i < n; i++) {
            for (int c = n; c >= 1; c--) { // each wall paid for at most once
                int before = Math.max(0, c - time[i] - 1); // wall i covers itself plus time[i] free walls
                best[c] = Math.min(best[c], best[before] + cost[i]);
            }
        }
        return (int) best[n];
    }
}
