class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int lo = matrix[0][0];
        int hi = matrix[n - 1][n - 1];
        while (lo < hi) { // smallest value v with count(<= v) >= k
            int mid = lo + (hi - lo) / 2; // rounds towards lo also for negative numbers when written this way
            if (countAtMost(matrix, mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Number of entries <= value: walk a staircase from the bottom-left corner. */
    private int countAtMost(int[][] matrix, int value) {
        int n = matrix.length;
        int row = n - 1;
        int col = 0;
        int count = 0;
        while (row >= 0 && col < n) {
            if (matrix[row][col] <= value) {
                count += row + 1; // this cell and everything above it in the column
                col++;
            } else {
                row--;
            }
        }
        return count;
    }
}
