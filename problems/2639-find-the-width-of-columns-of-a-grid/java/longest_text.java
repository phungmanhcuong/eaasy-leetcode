class Solution {
    public int[] findColumnWidth(int[][] grid) {
        int n = grid[0].length;
        int[] width = new int[n];
        for (int[] row : grid) {
            for (int c = 0; c < n; c++) {
                width[c] = Math.max(width[c], String.valueOf(row[c]).length()); // the minus sign counts
            }
        }
        return width;
    }
}
