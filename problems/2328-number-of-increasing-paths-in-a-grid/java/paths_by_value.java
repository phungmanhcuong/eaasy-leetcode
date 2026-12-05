class Solution {
    public int countPaths(int[][] grid) {
        final long mod = 1_000_000_007;
        int m = grid.length;
        int n = grid[0].length;
        Integer[] cells = new Integer[m * n];
        for (int i = 0; i < m * n; i++) {
            cells[i] = i;
        }
        Arrays.sort(cells, (a, b) -> grid[a / n][a % n] - grid[b / n][b % n]); // smallest values first
        long[] paths = new long[m * n]; // increasing paths that end at each cell
        long total = 0;
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int id : cells) {
            int r = id / n;
            int c = id % n;
            long p = 1; // the path made of this cell alone
            for (int[] s : steps) {
                int nr = r + s[0];
                int nc = c + s[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] < grid[r][c]) {
                    p += paths[nr * n + nc]; // extend every path ending at a smaller neighbour
                }
            }
            paths[id] = p % mod;
            total = (total + paths[id]) % mod;
        }
        return (int) total;
    }
}
