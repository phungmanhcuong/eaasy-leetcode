class Solution {
    public int numberOfWays(int n, int x) {
        final long mod = 1_000_000_007;
        long[] ways = new long[n + 1]; // ways[s]: sets of distinct powers adding up to s
        ways[0] = 1;
        for (int base = 1; ; base++) {
            long p = 1;
            for (int i = 0; i < x; i++) {
                p *= base;
            }
            if (p > n) {
                break;
            }
            for (int s = n; s >= p; s--) { // high to low: each power used at most once
                ways[s] = (ways[s] + ways[s - (int) p]) % mod;
            }
        }
        return (int) ways[n];
    }
}
