class Solution {
    public int sumOfPower(int[] nums, int k) {
        final long mod = 1_000_000_007;
        long[] ways = new long[k + 1]; // ways[s]: (outer, inner) choices so far whose inner sum is s
        ways[0] = 1;
        for (int x : nums) {
            for (int s = k; s >= 0; s--) {
                long take = s >= x ? ways[s - x] : 0; // x in both
                ways[s] = (2 * ways[s] + take) % mod; // x left out, or in the outer only
            }
        }
        return (int) ways[k];
    }
}
