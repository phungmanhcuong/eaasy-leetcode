class Solution {
    public int[] lastVisitedCell(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        int r = 0;
        int c = 0;
        seen[0][0] = true;
        while (true) {
            char d = grid[r][c];
            int nr = r + (d == 'D' ? 1 : d == 'U' ? -1 : 0);
            int nc = c + (d == 'R' ? 1 : d == 'L' ? -1 : 0);
            if (nr < 0 || nr >= m || nc < 0 || nc >= n || seen[nr][nc]) {
                return new int[] {r, c}; // the move is not made
            }
            seen[nr][nc] = true;
            r = nr;
            c = nc;
        }
    }
}
