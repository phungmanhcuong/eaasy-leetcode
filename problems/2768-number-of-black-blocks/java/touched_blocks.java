class Solution {
    public long[] countBlackBlocks(int m, int n, int[][] coordinates) {
        Map<Long, Integer> black = new HashMap<>(); // top-left corner of a block -> black cells in it
        for (int[] c : coordinates) {
            for (int r = c[0] - 1; r <= c[0]; r++) {
                for (int q = c[1] - 1; q <= c[1]; q++) {
                    if (r >= 0 && q >= 0 && r < m - 1 && q < n - 1) { // a block that contains this cell
                        black.merge((long) r * n + q, 1, Integer::sum);
                    }
                }
            }
        }
        long[] res = new long[5];
        for (int k : black.values()) {
            res[k]++;
        }
        res[0] = (long) (m - 1) * (n - 1) - black.size(); // all other blocks are white
        return res;
    }
}
