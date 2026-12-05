class Solution {
    public int[][] differenceOfDistinctValues(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] res = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                Set<Integer> before = new HashSet<>();
                for (int i = r - 1, j = c - 1; i >= 0 && j >= 0; i--, j--) {
                    before.add(grid[i][j]); // above-left on the diagonal
                }
                Set<Integer> after = new HashSet<>();
                for (int i = r + 1, j = c + 1; i < m && j < n; i++, j++) {
                    after.add(grid[i][j]); // below-right on the diagonal
                }
                res[r][c] = Math.abs(before.size() - after.size());
            }
        }
        return res;
    }
}
