class Solution {
    public int countTrapezoids(int[][] points) {
        final long mod = 1_000_000_007L;
        Map<Integer, Long> perRow = new HashMap<>(); // height -> number of points
        for (int[] p : points) {
            perRow.merge(p[1], 1L, Long::sum);
        }
        long total = 0;
        long seen = 0; // pairs on the heights handled so far
        for (long c : perRow.values()) {
            long pairs = c * (c - 1) / 2 % mod; // ways to pick a side on this height
            total = (total + pairs * seen) % mod; // pair it with every earlier height
            seen = (seen + pairs) % mod;
        }
        return (int) total;
    }
}
