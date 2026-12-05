class Solution {
    public int[] minEdgeReversals(int n, int[][] edges) {
        List<List<int[]>> adj = new ArrayList<>(); // {neighbour, cost to walk this way: 0 = with the arrow}
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], 0});
            adj.get(e[1]).add(new int[] {e[0], 1}); // against the arrow: must reverse
        }
        int[] order = new int[n];
        int[] parent = new int[n];
        int[] costFromParent = new int[n];
        Arrays.fill(parent, -1);
        boolean[] seen = new boolean[n];
        int size = 0;
        order[size++] = 0;
        seen[0] = true;
        int rootCost = 0;
        for (int i = 0; i < size; i++) { // BFS order from node 0
            int v = order[i];
            for (int[] e : adj.get(v)) {
                if (!seen[e[0]]) {
                    seen[e[0]] = true;
                    parent[e[0]] = v;
                    costFromParent[e[0]] = e[1];
                    rootCost += e[1];
                    order[size++] = e[0];
                }
            }
        }
        int[] res = new int[n];
        res[0] = rootCost;
        for (int i = 1; i < n; i++) { // parents come before children in BFS order
            int v = order[i];
            // the edge parent -> v flips its meaning: 0 becomes 1 and 1 becomes 0
            res[v] = res[parent[v]] + (costFromParent[v] == 0 ? 1 : -1);
        }
        return res;
    }
}
