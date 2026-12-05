class Solution {
    private int[] parent;
    private int[] size;

    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        parent = new int[m * n];
        size = new int[m * n];
        int best = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }
                int id = r * n + c;
                parent[id] = id;
                size[id] = 1;
                // join with the land cells already processed: above and to the left
                if (r > 0 && grid[r - 1][c] == 1) {
                    union(id, id - n);
                }
                if (c > 0 && grid[r][c - 1] == 1) {
                    union(id, id - 1);
                }
                best = Math.max(best, size[find(id)]);
            }
        }
        return best;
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
        if (ra == rb) {
            return;
        }
        if (size[ra] < size[rb]) { // attach the smaller tree under the larger
            int t = ra;
            ra = rb;
            rb = t;
        }
        parent[rb] = ra;
        size[ra] += size[rb];
    }
}
