class Solution {
    public long findMaximumNumber(long k, int x) {
        long lo = 0;
        long hi = 1L << 50; // the total price is already far above k here
        while (lo < hi) {
            long mid = (lo + hi + 1) / 2;
            if (price(mid, x) <= k) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    /** Set bits at positions x, 2x, 3x, ... (1-based) over all numbers 1..num. */
    private long price(long num, int x) {
        long total = 0;
        for (int b = x - 1; b < 55; b += x) { // 0-based bit b is position b + 1
            long cycle = 1L << (b + 1); // the bit repeats with this period
            long full = (num + 1) / cycle * (cycle / 2); // whole periods: half of each has the bit
            long rest = Math.max(0, (num + 1) % cycle - cycle / 2); // the last partial period
            total += full + rest;
        }
        return total;
    }
}
