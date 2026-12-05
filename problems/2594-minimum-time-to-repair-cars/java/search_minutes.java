class Solution {
    public long repairCars(int[] ranks, int cars) {
        int best = Integer.MAX_VALUE;
        for (int r : ranks) {
            best = Math.min(best, r);
        }
        long lo = 1;
        long hi = (long) best * cars * cars; // the best mechanic alone can do it by then
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long done = 0;
            for (int r : ranks) {
                done += (long) Math.sqrt((double) mid / r); // n cars take r * n^2 minutes
            }
            if (done >= cars) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
