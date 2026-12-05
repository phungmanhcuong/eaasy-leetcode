class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
        int lo = 1;
        int hi = 10_000_000; // the answer never needs to be higher than this
        if (!onTime(dist, hour, hi)) {
            return -1;
        }
        while (lo < hi) { // the smallest speed that is on time
            int mid = lo + (hi - lo) / 2;
            if (onTime(dist, hour, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private boolean onTime(int[] dist, double hour, int speed) {
        double time = 0;
        for (int i = 0; i < dist.length - 1; i++) {
            time += (dist[i] + speed - 1) / speed; // wait for the next whole hour
        }
        time += (double) dist[dist.length - 1] / speed; // the last train needs no waiting
        return time <= hour + 1e-9;
    }
}
