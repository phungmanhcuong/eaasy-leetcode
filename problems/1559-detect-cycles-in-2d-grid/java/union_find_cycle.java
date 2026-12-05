class Solution {
    private int[] parent;

    public boolean containsCycle(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        parent = new int[m * n];
        for (int i = 0; i < m * n; i++) {
            parent[i] = i;
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // each link between two neighbours is looked at once: to the right and downward
                if (c + 1 < n && grid[r][c] == grid[r][c + 1] && !union(r * n + c, r * n + c + 1)) {
                    return true;
                }
                if (r + 1 < m && grid[r][c] == grid[r + 1][c] && !union(r * n + c, (r + 1) * n + c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Joins the two groups; false if they were already one group (this link closes a cycle). */
    private boolean union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) {
            return false;
        }
        parent[ra] = rb;
        return true;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
