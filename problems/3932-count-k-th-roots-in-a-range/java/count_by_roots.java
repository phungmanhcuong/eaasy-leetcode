class Solution {
    public int countKthRoots(int l, int r, int k) {
        return powersUpTo(r, k) - powersUpTo(l - 1L, k);
    }

    /** How many y in [0, v] are k-th powers: 0, 1, ..., root(v). */
    private int powersUpTo(long v, int k) {
        if (v < 0) {
            return 0;
        }
        long x = (long) Math.pow(v, 1.0 / k); // a guess; fix it with exact checks
        while (x > 0 && pow(x, k) > v) {
            x--;
        }
        while (pow(x + 1, k) <= v) {
            x++;
        }
        return (int) x + 1; // x^k for x = 0 .. root
    }

    private long pow(long b, int k) { // b^k, capped just above 10^9 to avoid overflow
        long r = 1;
        for (int i = 0; i < k; i++) {
            r *= b;
            if (r > 2_000_000_000L) {
                return 2_000_000_001L;
            }
        }
        return r;
    }
}
