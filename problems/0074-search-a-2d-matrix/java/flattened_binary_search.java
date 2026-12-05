class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int lo = 0;
        int hi = m * n - 1; // positions of the matrix read row after row
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            int value = matrix[mid / n][mid % n]; // position -> (row, column)
            if (value == target) {
                return true;
            }
            if (value < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return false;
    }
}
