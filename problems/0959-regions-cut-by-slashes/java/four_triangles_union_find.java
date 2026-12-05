class Solution {
    private int[] parent;

    public int regionsBySlashes(String[] grid) {
        int n = grid.length;
        parent = new int[4 * n * n]; // per cell: 0 = top, 1 = right, 2 = bottom, 3 = left triangle
        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int base = 4 * (r * n + c);
                char ch = grid[r].charAt(c);
                if (ch != '/') { // ' ' or '\': top joins right, bottom joins left
                    union(base, base + 1);
                    union(base + 2, base + 3);
                }
                if (ch != '\\') { // ' ' or '/': top joins left, bottom joins right
                    union(base, base + 3);
                    union(base + 1, base + 2);
                }
                if (r + 1 < n) {
                    union(base + 2, 4 * ((r + 1) * n + c)); // bottom with the top of the cell below
                }
                if (c + 1 < n) {
                    union(base + 1, 4 * (r * n + c + 1) + 3); // right with the left of the cell to the right
                }
            }
        }
        int regions = 0;
        for (int i = 0; i < parent.length; i++) {
            if (find(i) == i) {
                regions++;
            }
        }
        return regions;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}
