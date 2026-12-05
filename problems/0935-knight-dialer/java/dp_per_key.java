class Solution {
    private static final int[][] MOVES = {
        {4, 6}, {6, 8}, {7, 9}, {4, 8}, {0, 3, 9}, {}, {0, 1, 7}, {2, 6}, {1, 3}, {2, 4}
    };

    public int knightDialer(int n) {
        final int mod = 1_000_000_007;
        long[] ways = new long[10]; // ways[d]: numbers of the current length whose last digit is d
        Arrays.fill(ways, 1);
        for (int hop = 1; hop < n; hop++) {
            long[] next = new long[10];
            for (int d = 0; d < 10; d++) {
                for (int to : MOVES[d]) {
                    next[to] = (next[to] + ways[d]) % mod;
                }
            }
            ways = next;
        }
        long total = 0;
        for (long w : ways) {
            total += w;
        }
        return (int) (total % mod);
    }
}
