class Solution {
    public int[] maxSubgraphScore(int n, int[][] edges, int[] good) {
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
        int[] down = new int[n]; // best part containing v inside v's subtree
        for (int i = n - 1; i >= 0; i--) {
            int v = order[i];
            down[v] += good[v] == 1 ? 1 : -1;
            if (parent[v] != -1 && down[v] > 0) {
                down[parent[v]] += down[v]; // a child helps only if it adds something
            }
        }
        int[] best = new int[n];
        for (int i = 0; i < n; i++) {
            int v = order[i];
            if (parent[v] == -1) {
                best[v] = down[v];
            } else {
                int fromParent = best[parent[v]] - Math.max(0, down[v]); // the parent's best without v's part
                best[v] = down[v] + Math.max(0, fromParent);
            }
        }
        return best;
    }
}
