class Solution {
    private int[][] grid;

    public int[][] specialGrid(int n) {
        int size = 1 << n;
        grid = new int[size][size];
        fill(0, 0, size, 0);
        return grid;
    }

    /** Fill the size x size square at (r, c) with start, start + 1, ... in the special order. */
    private void fill(int r, int c, int size, int start) {
        if (size == 1) {
            grid[r][c] = start;
            return;
        }
        int h = size / 2;
        int block = h * h; // numbers per quadrant
        fill(r, c + h, h, start); // top-right gets the smallest numbers
        fill(r + h, c + h, h, start + block); // then bottom-right
        fill(r + h, c, h, start + 2 * block); // then bottom-left
        fill(r, c, h, start + 3 * block); // top-left gets the largest
    }
}
