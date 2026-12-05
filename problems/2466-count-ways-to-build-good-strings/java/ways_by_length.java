class Solution {
    public int countGoodStrings(int low, int high, int zero, int one) {
        final long mod = 1_000_000_007;
        long[] ways = new long[high + 1]; // ways[len]: strings of exactly this length
        ways[0] = 1;
        long total = 0;
        for (int len = 1; len <= high; len++) {
            if (len >= zero) {
                ways[len] += ways[len - zero]; // ends with a block of zeros
            }
            if (len >= one) {
                ways[len] += ways[len - one]; // ends with a block of ones
            }
            ways[len] %= mod;
            if (len >= low) {
                total = (total + ways[len]) % mod;
            }
        }
        return (int) total;
    }
}
