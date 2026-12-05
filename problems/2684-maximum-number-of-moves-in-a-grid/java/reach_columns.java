class Solution {
    public int maxMoves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[] reach = new boolean[m]; // reachable cells in the current column
        Arrays.fill(reach, true); // we may start anywhere in the first column
        for (int c = 1; c < n; c++) {
            boolean[] next = new boolean[m];
            boolean any = false;
            for (int r = 0; r < m; r++) {
                for (int d = -1; d <= 1; d++) {
                    int pr = r + d;
                    if (pr >= 0 && pr < m && reach[pr] && grid[pr][c - 1] < grid[r][c]) {
                        next[r] = true; // a strictly bigger cell one step to the right
                        any = true;
                    }
                }
            }
            if (!any) {
                return c - 1; // nothing in this column can be reached
            }
            reach = next;
        }
        return n - 1;
    }
}
