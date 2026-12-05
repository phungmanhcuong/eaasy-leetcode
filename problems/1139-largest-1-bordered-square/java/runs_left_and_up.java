class Solution {
    public int largest1BorderedSquare(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] left = new int[rows][cols]; // ones ending at (r, c), going left
        int[][] up = new int[rows][cols]; // ones ending at (r, c), going up
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    left[r][c] = (c > 0 ? left[r][c - 1] : 0) + 1;
                    up[r][c] = (r > 0 ? up[r - 1][c] : 0) + 1;
                }
            }
        }
        int best = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // (r, c) as the bottom-right corner: the bottom and right sides limit the size
                for (int side = Math.min(left[r][c], up[r][c]); side > best; side--) {
                    // the top side ends at (r - side + 1, c), the left side ends at (r, c - side + 1)
                    if (left[r - side + 1][c] >= side && up[r][c - side + 1] >= side) {
                        best = side;
                        break;
                    }
                }
            }
        }
        return best * best;
    }
}
