class Solution {
    public long maxMatrixSum(int[][] matrix) {
        long total = 0;
        int negatives = 0;
        int smallest = Integer.MAX_VALUE; // the smallest absolute value
        for (int[] row : matrix) {
            for (int v : row) {
                total += Math.abs(v);
                if (v < 0) {
                    negatives++;
                }
                smallest = Math.min(smallest, Math.abs(v));
            }
        }
        // minus signs can be moved and cancelled in pairs; an odd one out sits on the smallest value
        return negatives % 2 == 0 ? total : total - 2L * smallest;
    }
}
