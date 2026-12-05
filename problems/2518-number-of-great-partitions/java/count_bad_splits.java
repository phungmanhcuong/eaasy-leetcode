class Solution {
    public int countPartitions(int[] nums, int k) {
        final long mod = 1_000_000_007;
        long total = 0;
        for (int x : nums) {
            total += x;
        }
        if (total < 2L * k) {
            return 0; // the two groups cannot both reach k
        }
        long[] ways = new long[k]; // ways[s]: subsets with sum exactly s (only sums below k matter)
        ways[0] = 1;
        long all = 1;
        for (int x : nums) {
            all = all * 2 % mod;
            for (int s = k - 1; s >= x; s--) {
                ways[s] = (ways[s] + ways[s - x]) % mod;
            }
        }
        long small = 0;
        for (long w : ways) {
            small = (small + w) % mod; // subsets whose sum is below k
        }
        // a bad split has one small group; since total >= 2k, the other group is not small
        return (int) (((all - 2 * small) % mod + mod) % mod);
    }
}
