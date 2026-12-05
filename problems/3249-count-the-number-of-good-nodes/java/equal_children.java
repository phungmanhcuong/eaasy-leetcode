class Solution {
    public int countGoodNodes(int[][] edges) {
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] order = new int[n]; // BFS order: parents before children
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        boolean[] seen = new boolean[n];
        int len = 0;
        order[len++] = 0;
        seen[0] = true;
        for (int i = 0; i < len; i++) {
            for (int u : adj.get(order[i])) {
                if (!seen[u]) {
                    seen[u] = true;
                    parent[u] = order[i];
                    order[len++] = u;
                }
            }
        }
        int[] size = new int[n];
        int[] childSize = new int[n]; // the size every child must have (0 = no child yet)
        boolean[] good = new boolean[n];
        Arrays.fill(good, true);
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            size[v] += 1;
            int p = parent[v];
            if (p != -1) {
                size[p] += size[v];
                if (childSize[p] == 0) {
                    childSize[p] = size[v];
                } else if (childSize[p] != size[v]) {
                    good[p] = false; // two children of different sizes
                }
            }
        }
        int count = 0;
        for (boolean g : good) {
            if (g) {
                count++;
            }
        }
        return count;
    }
}
