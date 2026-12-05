class Solution {
    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        // an order in which every node comes after its parent (root 0), without recursion
        int[] parent = new int[n];
        int[] order = new int[n];
        parent[0] = -1;
        int head = 0;
        int tail = 0;
        order[tail++] = 0;
        while (head < tail) {
            int u = order[head++];
            for (int v : adj.get(u)) {
                if (v != parent[u]) {
                    parent[v] = u;
                    order[tail++] = v;
                }
            }
        }
        int[] size = new int[n]; // nodes in the subtree
        int[] res = new int[n];
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int u = order[i];
            size[u]++;
            if (parent[u] >= 0) {
                size[parent[u]] += size[u];
                res[parent[u]] += res[u] + size[u]; // every node of the subtree is one edge farther from the parent
            }
        }
        // res[0] is now the true answer for the root; move the root down edge by edge
        for (int i = 1; i < n; i++) { // parents before children
            int u = order[i];
            // size[u] nodes get one step closer, the other n - size[u] one step farther
            res[u] = res[parent[u]] - size[u] + (n - size[u]);
        }
        return res;
    }
}
