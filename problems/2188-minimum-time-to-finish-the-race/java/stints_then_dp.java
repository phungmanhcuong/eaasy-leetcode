class Solution {
    public int minimumFinishTime(int[][] tires, int changeTime, int numLaps) {
        long[] stint = new long[20]; // stint[k]: the cheapest k laps on one tire
        Arrays.fill(stint, Long.MAX_VALUE);
        for (int[] t : tires) {
            long lap = t[0];
            long total = 0;
            for (int k = 1; k < 20 && lap <= changeTime + t[0]; k++) { // a slower lap than a change is never worth it
                total += lap;
                stint[k] = Math.min(stint[k], total);
                lap *= t[1];
            }
        }
        long[] best = new long[numLaps + 1]; // best[i]: the least time for i laps
        best[0] = -changeTime; // the first tire needs no change
        for (int i = 1; i <= numLaps; i++) {
            best[i] = Long.MAX_VALUE;
            for (int k = 1; k < 20 && k <= i; k++) { // the last stint has k laps
                if (stint[k] != Long.MAX_VALUE) {
                    best[i] = Math.min(best[i], best[i - k] + changeTime + stint[k]);
                }
            }
        }
        return (int) best[numLaps];
    }
}
