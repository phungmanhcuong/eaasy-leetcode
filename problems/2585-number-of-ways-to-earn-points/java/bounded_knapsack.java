class Solution {
    public int waysToReachTarget(int target, int[][] types) {
        final long mod = 1_000_000_007;
        long[] ways = new long[target + 1]; // ways[t]: ways to score exactly t with the types so far
        ways[0] = 1;
        for (int[] type : types) {
            long[] next = new long[target + 1];
            for (int t = 0; t <= target; t++) {
                for (int used = 0; used <= type[0] && used * type[1] <= t; used++) { // solve `used` of this type
                    next[t] = (next[t] + ways[t - used * type[1]]) % mod;
                }
            }
            ways = next;
        }
        return (int) ways[target];
    }
}
