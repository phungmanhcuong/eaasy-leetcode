class Solution {
    public long interactionCosts(int n, int[][] edges, int[] group) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int g = 0;
        for (int x : group) {
            g = Math.max(g, x);
        }
        int[] total = new int[g + 1]; // members of each group in the whole tree
        for (int x : group) {
            total[x]++;
        }
        int[] order = new int[n];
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
        int[][] below = new int[n][g + 1]; // members of each group in v's subtree
        long cost = 0;
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            below[v][group[v]]++;
            if (parent[v] != -1) {
                for (int c = 1; c <= g; c++) {
                    cost += (long) below[v][c] * (total[c] - below[v][c]); // pairs split by edge (v, parent)
                    below[parent[v]][c] += below[v][c];
                }
            }
        }
        return cost;
    }
}
