class Solution {
    public int countStableSubsequences(int[] nums) {
        final long mod = 1_000_000_007L;
        long[][] ways = new long[2][3]; // ways[p][r]: subsequences ending with r numbers of parity p in a row
        for (int x : nums) {
            int p = x % 2;
            int q = 1 - p;
            long one = (1 + ways[q][1] + ways[q][2]) % mod; // start here, or follow the other parity
            long two = ways[p][1]; // a second number of the same parity in a row
            ways[p][1] = (ways[p][1] + one) % mod;
            ways[p][2] = (ways[p][2] + two) % mod;
        }
        return (int) ((ways[0][1] + ways[0][2] + ways[1][1] + ways[1][2]) % mod);
    }
}
