class Solution {
    public int countEffective(int[] nums) {
        final long mod = 1_000_000_007L;
        int n = nums.length;
        int all = 0;
        for (int x : nums) {
            all |= x;
        }
        int[] bits = new int[32];
        int b = 0;
        for (int i = 0; i < 31; i++) {
            if ((all >> i & 1) == 1) {
                bits[b++] = i; // only bits of the total OR matter
            }
        }
        int[] inside = new int[1 << b]; // inside[mask]: numbers whose OR-bits lie inside mask
        for (int x : nums) {
            int m = 0;
            for (int t = 0; t < b; t++) {
                if ((x >> bits[t] & 1) == 1) {
                    m |= 1 << t;
                }
            }
            inside[m]++;
        }
        for (int t = 0; t < b; t++) { // sum over subsets
            for (int mask = 0; mask < (1 << b); mask++) {
                if ((mask >> t & 1) == 1) {
                    inside[mask] += inside[mask ^ (1 << t)];
                }
            }
        }
        long[] pow2 = new long[n + 1];
        pow2[0] = 1;
        for (int i = 1; i <= n; i++) {
            pow2[i] = pow2[i - 1] * 2 % mod;
        }
        int full = (1 << b) - 1;
        long total = 0;
        for (int group = 1; group <= full; group++) { // the set takes every holder of these bits
            int avoid = inside[full ^ group]; // numbers with none of these bits: free to take or leave
            long ways = pow2[avoid];
            total = Integer.bitCount(group) % 2 == 1 ? (total + ways) % mod : (total - ways + mod) % mod;
        }
        return (int) total;
    }
}
