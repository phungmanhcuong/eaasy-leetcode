class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r = 0;
        int c = matrix[0].length - 1; // top-right corner: smallest of its column, largest of its row
        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] == target) {
                return true;
            }
            if (matrix[r][c] > target) {
                c--; // everything below in this column is larger still: drop the column
            } else {
                r++; // everything to the left in this row is smaller still: drop the row
            }
        }
        return false;
    }
}
