class Solution {
    public int findMaxVal(int n, int[][] restrictions, int[] diff) {
        long[] limit = new long[n];
        Arrays.fill(limit, Long.MAX_VALUE / 4);
        limit[0] = 0; // the sequence starts at 0
        for (int[] r : restrictions) {
            limit[r[0]] = Math.min(limit[r[0]], r[1]);
        }
        for (int i = 1; i < n; i++) {
            limit[i] = Math.min(limit[i], limit[i - 1] + diff[i - 1]); // what the left neighbour allows
        }
        for (int i = n - 2; i >= 0; i--) {
            limit[i] = Math.min(limit[i], limit[i + 1] + diff[i]); // what the right neighbour allows
        }
        long best = 0;
        for (long v : limit) {
            best = Math.max(best, v);
        }
        return (int) best;
    }
}
