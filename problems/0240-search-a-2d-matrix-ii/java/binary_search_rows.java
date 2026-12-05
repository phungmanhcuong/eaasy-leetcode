class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for (int[] row : matrix) {
            if (row[0] > target) {
                break; // rows start with rising values: no later row can contain the target
            }
            if (row[row.length - 1] < target) {
                continue; // this row is entirely too small
            }
            if (Arrays.binarySearch(row, target) >= 0) {
                return true;
            }
        }
        return false;
    }
}
