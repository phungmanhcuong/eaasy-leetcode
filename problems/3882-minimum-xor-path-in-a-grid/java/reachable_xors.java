class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] row = new boolean[n][]; // reachable XORs for each cell of the current row
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                boolean[] from = new boolean[1024]; // XORs that can arrive here, before this cell
                if (i == 0 && j == 0) {
                    from[0] = true;
                }
                if (i > 0) {
                    for (int x = 0; x < 1024; x++) {
                        from[x] |= row[j][x]; // from above
                    }
                }
                if (j > 0) {
                    for (int x = 0; x < 1024; x++) {
                        from[x] |= row[j - 1][x]; // from the left
                    }
                }
                boolean[] here = new boolean[1024];
                for (int x = 0; x < 1024; x++) {
                    if (from[x]) {
                        here[x ^ grid[i][j]] = true;
                    }
                }
                row[j] = here;
            }
        }
        for (int x = 0; x < 1024; x++) {
            if (row[n - 1][x]) {
                return x;
            }
        }
        return -1;
    }
}
