class Solution {
    public long maxPower(int[] stations, int r, int k) {
        int n = stations.length;
        long[] power = new long[n]; // power from the existing stations (a sliding sum)
        long window = 0;
        for (int i = 0; i < Math.min(n, r); i++) {
            window += stations[i];
        }
        for (int i = 0; i < n; i++) {
            if (i + r < n) {
                window += stations[i + r];
            }
            if (i - r - 1 >= 0) {
                window -= stations[i - r - 1];
            }
            power[i] = window;
        }
        long lo = 0;
        long hi = 0;
        for (long p : power) {
            hi = Math.max(hi, p);
        }
        hi += k;
        while (lo < hi) { // the largest minimum power we can reach
            long mid = lo + (hi - lo + 1) / 2;
            if (reach(power, r, k, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    private boolean reach(long[] power, int r, long k, long target) {
        int n = power.length;
        long[] endAdd = new long[n + 1]; // added power that stops counting at this city
        long added = 0;
        for (int i = 0; i < n; i++) {
            added -= endAdd[i];
            long have = power[i] + added;
            if (have < target) {
                long need = target - have;
                if (need > k) {
                    return false;
                }
                k -= need;
                added += need; // stations at i + r cover cities i .. i + 2r
                int stop = Math.min(n, i + 2 * r + 1);
                endAdd[stop] += need;
            }
        }
        return true;
    }
}
