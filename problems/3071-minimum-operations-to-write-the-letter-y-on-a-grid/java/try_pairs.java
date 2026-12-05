class Solution {
    public int minimumOperationsToWriteY(int[][] grid) {
        int n = grid.length;
        int c = n / 2; // the centre
        int[] onY = new int[3];
        int[] offY = new int[3];
        for (int r = 0; r < n; r++) {
            for (int col = 0; col < n; col++) {
                boolean y = (r <= c && (col == r || col == n - 1 - r)) || (r > c && col == c);
                if (y) {
                    onY[grid[r][col]]++;
                } else {
                    offY[grid[r][col]]++;
                }
            }
        }
        int yCells = onY[0] + onY[1] + onY[2];
        int otherCells = offY[0] + offY[1] + offY[2];
        int best = Integer.MAX_VALUE;
        for (int a = 0; a < 3; a++) { // the value on the Y
            for (int b = 0; b < 3; b++) { // the value everywhere else
                if (a != b) {
                    best = Math.min(best, (yCells - onY[a]) + (otherCells - offY[b]));
                }
            }
        }
        return best;
    }
}
