class Solution {
    public int sumOfGoodSubsequences(int[] nums) {
        final long mod = 1_000_000_007;
        Map<Integer, Long> count = new HashMap<>(); // good subsequences ending with each value
        Map<Integer, Long> sum = new HashMap<>(); // total of their sums
        for (int x : nums) {
            long c = (1 + count.getOrDefault(x - 1, 0L) + count.getOrDefault(x + 1, 0L)) % mod; // alone, or extend
            long s = (sum.getOrDefault(x - 1, 0L) + sum.getOrDefault(x + 1, 0L) + c * x) % mod; // x adds to each
            count.merge(x, c, (a, b) -> (a + b) % mod);
            sum.merge(x, s, (a, b) -> (a + b) % mod);
        }
        long total = 0;
        for (long s : sum.values()) {
            total = (total + s) % mod;
        }
        return (int) total;
    }
}
