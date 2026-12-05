class Solution {
    public int[][] reverseSubmatrix(int[][] grid, int x, int y, int k) {
        for (int top = x, bottom = x + k - 1; top < bottom; top++, bottom--) {
            for (int j = y; j < y + k; j++) { // only the part inside the square
                int t = grid[top][j];
                grid[top][j] = grid[bottom][j];
                grid[bottom][j] = t;
            }
        }
        return grid;
    }
}
