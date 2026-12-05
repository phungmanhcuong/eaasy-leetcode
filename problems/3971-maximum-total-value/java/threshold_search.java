class Solution {
    public int maxTotalValue(int[] value, int[] decay, int m) {
        long lo = 1;
        long hi = 1;
        for (int v : value) {
            hi = Math.max(hi, v);
        }
        long total;
        if (count(value, decay, 1) <= m) {
            total = sumAtLeast(value, decay, 1); // every positive gain fits
        } else {
            while (lo < hi) { // largest t with at least m gains >= t
                long mid = (lo + hi + 1) / 2;
                if (count(value, decay, mid) >= m) {
                    lo = mid;
                } else {
                    hi = mid - 1;
                }
            }
            long t = lo;
            long above = count(value, decay, t + 1); // fewer than m gains are bigger than t
            total = sumAtLeast(value, decay, t + 1) + (m - above) * t; // the rest are worth exactly t
        }
        return (int) (total % 1_000_000_007L);
    }

    private long count(int[] value, int[] decay, long t) { // how many gains are >= t
        long c = 0;
        for (int i = 0; i < value.length; i++) {
            if (value[i] >= t) {
                c += (value[i] - t) / decay[i] + 1;
            }
        }
        return c;
    }

    private long sumAtLeast(int[] value, int[] decay, long t) { // the sum of all gains >= t
        long s = 0;
        for (int i = 0; i < value.length; i++) {
            if (value[i] >= t) {
                long c = (value[i] - t) / decay[i] + 1; // gains v, v - d, ..., v - (c - 1) d
                s += c * value[i] - (long) decay[i] * (c * (c - 1) / 2);
            }
        }
        return s;
    }
}
