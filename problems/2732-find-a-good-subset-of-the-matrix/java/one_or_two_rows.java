class Solution {
    public List<Integer> goodSubsetofBinaryMatrix(int[][] grid) {
        int[] firstRow = new int[32]; // first row index with each column mask (+1; 0 = none)
        for (int r = 0; r < grid.length; r++) {
            int mask = 0;
            for (int c = 0; c < grid[r].length; c++) {
                mask |= grid[r][c] << c;
            }
            if (mask == 0) {
                return List.of(r); // a row of zeros is good on its own
            }
            if (firstRow[mask] == 0) {
                firstRow[mask] = r + 1;
            }
        }
        for (int a = 1; a < 32; a++) {
            for (int b = a + 1; b < 32; b++) {
                if ((a & b) == 0 && firstRow[a] > 0 && firstRow[b] > 0) { // no column with two 1s
                    int x = firstRow[a] - 1;
                    int y = firstRow[b] - 1;
                    return List.of(Math.min(x, y), Math.max(x, y));
                }
            }
        }
        return List.of();
    }
}
