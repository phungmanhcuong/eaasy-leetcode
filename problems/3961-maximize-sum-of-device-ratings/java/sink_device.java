class Solution {
    public long maxRatings(int[][] units) {
        int m = units.length;
        int n = units[0].length;
        if (n == 1) {
            long total = 0;
            for (int[] d : units) {
                total += d[0]; // moving a unit only empties its device
            }
            return total;
        }
        long overallMin = Long.MAX_VALUE;
        long sumSecond = 0;
        long minSecond = Long.MAX_VALUE;
        for (int[] d : units) {
            long a = Long.MAX_VALUE; // smallest unit
            long b = Long.MAX_VALUE; // second smallest
            for (int v : d) {
                if (v < a) {
                    b = a;
                    a = v;
                } else if (v < b) {
                    b = v;
                }
            }
            overallMin = Math.min(overallMin, a);
            sumSecond += b;
            minSecond = Math.min(minSecond, b);
        }
        return overallMin + sumSecond - minSecond; // one device takes all the small units
    }
}
