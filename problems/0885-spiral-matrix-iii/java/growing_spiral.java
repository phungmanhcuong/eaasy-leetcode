class Solution {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int[][] res = new int[rows * cols][];
        int found = 0;
        int[] dr = {0, 1, 0, -1}; // east, south, west, north
        int[] dc = {1, 0, -1, 0};
        int r = rStart;
        int c = cStart;
        res[found++] = new int[] {r, c};
        int dir = 0;
        for (int side = 1; found < rows * cols; side++) { // side lengths 1, 1, 2, 2, 3, 3, ...
            for (int repeat = 0; repeat < 2; repeat++) {
                for (int step = 0; step < side; step++) {
                    r += dr[dir];
                    c += dc[dir];
                    if (r >= 0 && r < rows && c >= 0 && c < cols) {
                        res[found++] = new int[] {r, c}; // outside the grid the walk goes on, nothing is recorded
                    }
                }
                dir = (dir + 1) % 4;
            }
        }
        return res;
    }
}
