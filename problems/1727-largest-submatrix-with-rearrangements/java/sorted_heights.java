class Solution {
    public int largestSubmatrix(int[][] matrix) {
        int n = matrix[0].length;
        int[] height = new int[n]; // 1s stacked up in each column, ending at the current row
        int best = 0;
        for (int[] row : matrix) {
            for (int c = 0; c < n; c++) {
                height[c] = row[c] == 1 ? height[c] + 1 : 0;
            }
            int[] sorted = height.clone();
            Arrays.sort(sorted); // columns may be reordered, so put the tallest together
            for (int i = n - 1; i >= 0; i--) {
                int width = n - i; // the tallest `width` columns are all at least sorted[i] tall
                best = Math.max(best, sorted[i] * width);
            }
        }
        return best;
    }
}
