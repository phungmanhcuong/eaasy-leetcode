class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r = 0;
        int c = matrix[0].length - 1; // top-right corner: largest of its row, smallest of its column
        while (r < matrix.length && c >= 0) {
            int value = matrix[r][c];
            if (value == target) {
                return true;
            }
            if (value > target) {
                c--; // everything below in this column is even larger: the column is out
            } else {
                r++; // everything to the left in this row is even smaller: the row is out
            }
        }
        return false;
    }
}
