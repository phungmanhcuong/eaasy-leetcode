class Solution {
    public int[][] constructGridLayout(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int corner = 0;
        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() < adj.get(corner).size()) {
                corner = i; // corners have the fewest neighbours
            }
        }
        boolean[] used = new boolean[n];
        List<Integer> first = new ArrayList<>();
        first.add(corner);
        used[corner] = true;
        int cornerDegree = adj.get(corner).size();
        int cur = corner;
        while (true) { // walk along the edge of the grid to the next corner
            int next = -1;
            for (int u : adj.get(cur)) {
                if (!used[u] && (next == -1 || adj.get(u).size() < adj.get(next).size())) {
                    next = u; // the edge of the grid has the fewest neighbours
                }
            }
            if (next == -1) {
                break; // the path ended (a single row)
            }
            first.add(next);
            used[next] = true;
            cur = next;
            if (cornerDegree > 1 && adj.get(next).size() == cornerDegree) {
                break; // reached the other corner of this row
            }
        }
        int width = first.size();
        int height = n / width;
        int[][] grid = new int[height][width];
        for (int j = 0; j < width; j++) {
            grid[0][j] = first.get(j);
        }
        for (int i = 1; i < height; i++) {
            for (int j = 0; j < width; j++) {
                for (int u : adj.get(grid[i - 1][j])) {
                    if (!used[u]) { // the only unused neighbour is the cell below
                        grid[i][j] = u;
                        used[u] = true;
                        break;
                    }
                }
            }
        }
        return grid;
    }
}
