class Solution {
    public int maxPathScore(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int cap = Math.min(k, m + n); // a path never spends more than its cell count
        int[][] prev = new int[n][cap + 1]; // previous row: best score with exactly c spent (-1: none)
        int[][] cur = new int[n][cap + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(cur[j], -1);
                int v = grid[i][j];
                int cost = v == 0 ? 0 : 1;
                for (int c = cost; c <= cap; c++) {
                    int before;
                    if (i == 0 && j == 0) {
                        before = c - cost == 0 ? 0 : -1; // the start
                    } else {
                        before = -1;
                        if (i > 0) {
                            before = Math.max(before, prev[j][c - cost]);
                        }
                        if (j > 0) {
                            before = Math.max(before, cur[j - 1][c - cost]);
                        }
                    }
                    if (before >= 0) {
                        cur[j][c] = before + v;
                    }
                }
            }
            int[][] t = prev;
            prev = cur;
            cur = t;
        }
        int best = -1;
        for (int c = 0; c <= cap; c++) {
            best = Math.max(best, prev[n - 1][c]);
        }
        return best;
    }
}
