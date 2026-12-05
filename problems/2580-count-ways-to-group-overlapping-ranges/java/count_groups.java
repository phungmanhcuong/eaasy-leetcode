class Solution {
    public int countWays(int[][] ranges) {
        final long mod = 1_000_000_007;
        int[][] r = ranges.clone();
        Arrays.sort(r, (a, b) -> Integer.compare(a[0], b[0]));
        long ways = 1;
        int end = -1; // the end of the current block
        for (int[] x : r) {
            if (x[0] > end) {
                ways = ways * 2 % mod; // a new block: it picks a group on its own
            }
            end = Math.max(end, x[1]);
        }
        return (int) ways;
    }
}
