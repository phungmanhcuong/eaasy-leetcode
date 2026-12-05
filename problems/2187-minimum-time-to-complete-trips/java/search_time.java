class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long fastest = Long.MAX_VALUE;
        for (int t : time) {
            fastest = Math.min(fastest, t);
        }
        long lo = 1;
        long hi = fastest * totalTrips; // the fastest bus alone is enough by then
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long trips = 0;
            for (int t : time) {
                trips += mid / t;
                if (trips >= totalTrips) {
                    break; // enough already; also avoids overflow
                }
            }
            if (trips >= totalTrips) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
