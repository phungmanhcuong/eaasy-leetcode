class Solution {
    public int[] findBall(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] res = new int[n];
        for (int start = 0; start < n; start++) {
            int col = start;
            for (int r = 0; r < m && col != -1; r++) {
                int dir = grid[r][col]; // 1: board slopes right, -1: slopes left
                int next = col + dir;
                if (next < 0 || next >= n || grid[r][next] != dir) {
                    col = -1; // hits a wall, or the neighbour slopes the other way (a V)
                } else {
                    col = next;
                }
            }
            res[start] = col;
        }
        return res;
    }
}
