class Solution {
    private int[] parent;
    private int[] size;

    public int[] hitBricks(int[][] grid, int[][] hits) {
        int m = grid.length;
        int n = grid[0].length;
        int roof = m * n; // a virtual node joined to every brick of the top row
        parent = new int[m * n + 1];
        size = new int[m * n + 1];
        for (int i = 0; i <= m * n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        int[][] g = new int[m][];
        for (int r = 0; r < m; r++) {
            g[r] = grid[r].clone();
        }
        for (int[] h : hits) {
            g[h[0]][h[1]] = 0; // the wall after all hits
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (g[r][c] == 1) {
                    connect(g, r, c, m, n, roof);
                }
            }
        }
        int[] res = new int[hits.length];
        for (int i = hits.length - 1; i >= 0; i--) { // put the bricks back, last hit first
            int r = hits[i][0];
            int c = hits[i][1];
            if (grid[r][c] == 0) {
                continue; // there never was a brick
            }
            int before = size[find(roof)];
            g[r][c] = 1;
            connect(g, r, c, m, n, roof);
            int after = size[find(roof)];
            res[i] = Math.max(0, after - before - 1); // newly stable bricks, not counting the restored one
        }
        return res;
    }

    private void connect(int[][] g, int r, int c, int m, int n, int roof) {
        int id = r * n + c;
        if (r == 0) {
            union(id, roof);
        }
        if (r > 0 && g[r - 1][c] == 1) {
            union(id, id - n);
        }
        if (r + 1 < m && g[r + 1][c] == 1) {
            union(id, id + n);
        }
        if (c > 0 && g[r][c - 1] == 1) {
            union(id, id - 1);
        }
        if (c + 1 < n && g[r][c + 1] == 1) {
            union(id, id + 1);
        }
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra != rb) {
            parent[ra] = rb;
            size[rb] += size[ra];
        }
    }
}
