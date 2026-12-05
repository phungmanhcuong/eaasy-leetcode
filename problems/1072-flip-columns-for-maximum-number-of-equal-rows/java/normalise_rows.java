class Solution {
    public int maxEqualRowsAfterFlips(int[][] matrix) {
        Map<String, Integer> count = new HashMap<>();
        int best = 0;
        for (int[] row : matrix) {
            StringBuilder key = new StringBuilder();
            for (int x : row) {
                key.append(x ^ row[0]); // a row and its complement get the same pattern (starting with 0)
            }
            best = Math.max(best, count.merge(key.toString(), 1, Integer::sum));
        }
        return best;
    }
}
