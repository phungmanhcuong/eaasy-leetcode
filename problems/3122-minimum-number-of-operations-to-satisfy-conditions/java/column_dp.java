class Solution {
    public int minimumOperations(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] best = new int[10]; // best total so far if the previous column became value v
        for (int c = 0; c < n; c++) {
            int[] have = new int[10];
            for (int[] row : grid) {
                have[row[c]]++;
            }
            int[] next = new int[10];
            for (int v = 0; v < 10; v++) {
                int prev = Integer.MAX_VALUE;
                for (int u = 0; u < 10; u++) {
                    if (u != v || c == 0) { // neighbouring columns must differ
                        prev = Math.min(prev, best[u]);
                    }
                }
                next[v] = prev + (m - have[v]); // change every cell that is not v
            }
            best = next;
        }
        int ans = Integer.MAX_VALUE;
        for (int v : best) {
            ans = Math.min(ans, v);
        }
        return ans;
    }
}
