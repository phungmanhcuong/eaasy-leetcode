class Solution {
    public long maximumScoreAfterOperations(int[][] edges, int[] values) {
        int n = values.length;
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
        int size = 0;
        order[size++] = 0;
        seen[0] = true;
        for (int i = 0; i < size; i++) {
            for (int u : adj.get(order[i])) {
                if (!seen[u]) {
                    seen[u] = true;
                    parent[u] = order[i];
                    order[size++] = u;
                }
            }
        }
        long[] childCost = new long[n]; // sum of keep[child] over the children
        boolean[] hasChild = new boolean[n];
        long total = 0;
        long rootKeep = 0;
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            total += values[v];
            // keep[v]: the cheapest amount to leave behind so every path below v keeps a node
            long keep = hasChild[v] ? Math.min(values[v], childCost[v]) : values[v];
            if (parent[v] == -1) {
                rootKeep = keep;
            } else {
                childCost[parent[v]] += keep;
                hasChild[parent[v]] = true;
            }
        }
        return total - rootKeep;
    }
}
