/** Point set and range minimum in O(log n). Change combine() and EMPTY for sum, max, gcd, ... */
final class SegmentTree {
    private static final long EMPTY = Long.MAX_VALUE;
    private final int n;
    private final long[] t;

    SegmentTree(int[] nums) {
        n = nums.length;
        t = new long[2 * n];
        for (int i = 0; i < n; i++) {
            t[n + i] = nums[i]; // leaves sit at n .. 2n - 1
        }
        for (int i = n - 1; i > 0; i--) {
            t[i] = combine(t[2 * i], t[2 * i + 1]);
        }
    }

    private static long combine(long a, long b) {
        return Math.min(a, b);
    }

    void set(int i, long value) {
        i += n;
        t[i] = value;
        for (i /= 2; i >= 1; i /= 2) {
            t[i] = combine(t[2 * i], t[2 * i + 1]);
        }
    }

    long query(int l, int r) { // inclusive
        long res = EMPTY;
        for (l += n, r += n + 1; l < r; l /= 2, r /= 2) {
            if ((l & 1) == 1) {
                res = combine(res, t[l++]);
            }
            if ((r & 1) == 1) {
                res = combine(res, t[--r]);
            }
        }
        return res;
    }
}
