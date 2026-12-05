class Solution {
    public int specialTriplets(int[] nums) {
        final long mod = 1_000_000_007L;
        Map<Integer, Long> left = new HashMap<>();
        Map<Integer, Long> right = new HashMap<>();
        for (int x : nums) {
            right.merge(x, 1L, Long::sum);
        }
        long total = 0;
        for (int x : nums) {
            right.merge(x, -1L, Long::sum); // x is the middle now, not on the right
            long want = 2L * x;
            if (want <= Integer.MAX_VALUE) {
                int w = (int) want;
                total = (total + left.getOrDefault(w, 0L) * right.getOrDefault(w, 0L)) % mod;
            }
            left.merge(x, 1L, Long::sum);
        }
        return (int) total;
    }
}
