class Solution {
    private int[][] rowNext; // rowNext[r][c]: a candidate for the first unvisited column >= c in row r
    private int[][] colNext; // colNext[c][r]: the same for rows in column c

    public int minimumVisitedCells(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        rowNext = new int[m][n + 1];
        colNext = new int[n][m + 1];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c <= n; c++) {
                rowNext[r][c] = c;
            }
        }
        for (int c = 0; c < n; c++) {
            for (int r = 0; r <= m; r++) {
                colNext[c][r] = r;
            }
        }
        int[][] dist = new int[m][n];
        dist[0][0] = 1; // cells visited so far, the start included
        rowNext[0][0] = 1;
        colNext[0][0] = 1;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0});
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int r = cur[0];
            int c = cur[1];
            if (r == m - 1 && c == n - 1) {
                return dist[r][c];
            }
            int reach = grid[r][c];
            for (int k = find(rowNext[r], c + 1); k <= Math.min(n - 1, c + reach); k = find(rowNext[r], k + 1)) {
                visit(r, k, dist[r][c] + 1, dist, queue);
            }
            for (int k = find(colNext[c], r + 1); k <= Math.min(m - 1, r + reach); k = find(colNext[c], k + 1)) {
                visit(k, c, dist[r][c] + 1, dist, queue);
            }
        }
        return -1;
    }

    private void visit(int r, int c, int d, int[][] dist, Deque<int[]> queue) {
        dist[r][c] = d;
        rowNext[r][c] = c + 1; // skip this cell from now on, in its row...
        colNext[c][r] = r + 1; // ...and in its column
        queue.add(new int[] {r, c});
    }

    private int find(int[] next, int x) {
        int root = x;
        while (next[root] != root) {
            root = next[root];
        }
        while (next[x] != root) { // shorten the path for later searches
            int t = next[x];
            next[x] = root;
            x = t;
        }
        return root;
    }
}
