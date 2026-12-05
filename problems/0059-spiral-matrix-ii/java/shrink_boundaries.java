class Solution {
    public int[][] generateMatrix(int n) {
        int[][] res = new int[n][n];
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;
        int next = 1;
        while (top <= bottom) { // square: rows and columns run out together
            for (int c = left; c <= right; c++) {
                res[top][c] = next++;
            }
            top++;
            for (int r = top; r <= bottom; r++) {
                res[r][right] = next++;
            }
            right--;
            for (int c = right; c >= left; c--) {
                res[bottom][c] = next++;
            }
            bottom--;
            for (int r = bottom; r >= top; r--) {
                res[r][left] = next++;
            }
            left++;
        }
        return res;
    }
}
