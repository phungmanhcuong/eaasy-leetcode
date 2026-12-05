class Solution {
    public long minimumTime(int[] d, int[] r) {
        long l = (long) r[0] / gcd(r[0], r[1]) * r[1]; // both recharge at multiples of this
        long lo = 1;
        long hi = 4_000_000_000_000_000_000L / 1_000; // safely above any answer
        while (lo < hi) {
            long t = lo + (hi - lo) / 2;
            boolean ok = t - t / r[0] >= d[0] // drone 0 has enough free hours
                    && t - t / r[1] >= d[1] // drone 1 too
                    && t - t / l >= (long) d[0] + d[1]; // and together they have enough
            if (ok) {
                hi = t;
            } else {
                lo = t + 1;
            }
        }
        return lo;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
