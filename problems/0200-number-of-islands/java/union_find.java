class Solution {
    private int[] parent;
    private int groups;

    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        parent = new int[m * n];
        groups = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == '1') {
                    parent[r * n + c] = r * n + c;
                    groups++; // every land cell starts as its own island
                }
            }
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] != '1') {
                    continue;
                }
                if (r + 1 < m && grid[r + 1][c] == '1') {
                    union(r * n + c, (r + 1) * n + c); // looking down and right covers every adjacent pair once
                }
                if (c + 1 < n && grid[r][c + 1] == '1') {
                    union(r * n + c, r * n + c + 1);
                }
            }
        }
        return groups;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path halving
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra != rb) {
            parent[ra] = rb;
            groups--; // two islands became one
        }
    }
}
