class Solution {
    public int countServers(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] inRow = new int[m];
        int[] inCol = new int[n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    inRow[r]++;
                    inCol[c]++;
                }
            }
        }
        int count = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1 && (inRow[r] > 1 || inCol[c] > 1)) {
                    count++; // another server shares its row or its column
                }
            }
        }
        return count;
    }
}
