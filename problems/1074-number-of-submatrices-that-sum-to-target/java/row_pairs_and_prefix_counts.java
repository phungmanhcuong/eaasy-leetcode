class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int total = 0;
        for (int top = 0; top < rows; top++) {
            int[] column = new int[cols]; // column[c]: sum of matrix[top..bottom][c]
            for (int bottom = top; bottom < rows; bottom++) {
                for (int c = 0; c < cols; c++) {
                    column[c] += matrix[bottom][c];
                }
                // one-dimensional problem: subarrays of `column` with sum `target`
                Map<Integer, Integer> seen = new HashMap<>();
                seen.put(0, 1);
                int prefix = 0;
                for (int c = 0; c < cols; c++) {
                    prefix += column[c];
                    total += seen.getOrDefault(prefix - target, 0);
                    seen.merge(prefix, 1, Integer::sum);
                }
            }
        }
        return total;
    }
}
