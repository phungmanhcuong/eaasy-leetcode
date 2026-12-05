class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        boolean[] oddRow = new boolean[m];
        boolean[] oddCol = new boolean[n];
        for (int[] idx : indices) {
            oddRow[idx[0]] = !oddRow[idx[0]];
            oddCol[idx[1]] = !oddCol[idx[1]];
        }
        int rows = 0;
        for (boolean b : oddRow) {
            if (b) {
                rows++;
            }
        }
        int cols = 0;
        for (boolean b : oddCol) {
            if (b) {
                cols++;
            }
        }
        // a cell's value is (row increments) + (column increments): odd iff exactly one of them is odd
        return rows * (n - cols) + (m - rows) * cols;
    }
}
