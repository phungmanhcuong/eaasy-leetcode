class Solution {
    public int numWays(int steps, int arrLen) {
        final int mod = 1_000_000_007;
        int width = Math.min(arrLen, steps / 2 + 1); // farther positions cannot get back to 0 in time
        long[] ways = new long[width]; // ways[p]: walks of the current length that end at position p
        ways[0] = 1;
        for (int s = 0; s < steps; s++) {
            long[] next = new long[width];
            for (int p = 0; p < width; p++) {
                long v = ways[p]; // stay
                if (p > 0) {
                    v += ways[p - 1]; // came from the left
                }
                if (p + 1 < width) {
                    v += ways[p + 1]; // came from the right
                }
                next[p] = v % mod;
            }
            ways = next;
        }
        return (int) ways[0];
    }
}
