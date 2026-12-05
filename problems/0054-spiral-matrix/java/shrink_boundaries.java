class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) {
                res.add(matrix[top][c]); // top row, left to right
            }
            top++;
            for (int r = top; r <= bottom; r++) {
                res.add(matrix[r][right]); // right column, downwards
            }
            right--;
            if (top <= bottom) { // a row is left: without this test a single row would be read twice
                for (int c = right; c >= left; c--) {
                    res.add(matrix[bottom][c]); // bottom row, right to left
                }
                bottom--;
            }
            if (left <= right) { // a column is left
                for (int r = bottom; r >= top; r--) {
                    res.add(matrix[r][left]); // left column, upwards
                }
                left++;
            }
        }
        return res;
    }
}
