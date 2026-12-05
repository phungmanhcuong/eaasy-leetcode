class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] grid = new int[m][n];
        for (int[] row : grid) {
            Arrays.fill(row, -1);
        }
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}}; // right, down, left, up
        int r = 0;
        int c = 0;
        int d = 0;
        for (ListNode node = head; node != null; node = node.next) {
            grid[r][c] = node.val;
            int nr = r + dirs[d][0];
            int nc = c + dirs[d][1];
            if (nr < 0 || nr >= m || nc < 0 || nc >= n || grid[nr][nc] != -1) {
                d = (d + 1) % 4; // a wall or a filled cell: turn right
                nr = r + dirs[d][0];
                nc = c + dirs[d][1];
            }
            r = nr;
            c = nc;
        }
        return grid;
    }
}
