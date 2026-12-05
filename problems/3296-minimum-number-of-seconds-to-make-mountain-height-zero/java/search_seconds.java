class Solution {
    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        int slowest = 0;
        for (int t : workerTimes) {
            slowest = Math.max(slowest, t);
        }
        long lo = 1;
        long hi = (long) slowest * mountainHeight * (mountainHeight + 1) / 2; // even the slowest alone finishes by then
        while (lo < hi) {
            long mid = (lo + hi) / 2;
            if (units(workerTimes, mid) >= mountainHeight) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Total units all workers can remove in time T. */
    private long units(int[] workerTimes, long T) {
        long total = 0;
        for (int t : workerTimes) {
            long limit = T / t; // need x(x + 1)/2 <= limit
            long x = (long) ((Math.sqrt(8.0 * limit + 1) - 1) / 2);
            while (x * (x + 1) / 2 > limit) {
                x--; // fix rounding of the square root
            }
            while ((x + 1) * (x + 2) / 2 <= limit) {
                x++;
            }
            total += x;
        }
        return total;
    }
}
