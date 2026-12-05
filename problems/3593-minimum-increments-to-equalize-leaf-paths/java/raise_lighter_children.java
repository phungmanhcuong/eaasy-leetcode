class Solution {
    public int minIncrease(int n, int[][] edges, int[] cost) {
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
        long[] heaviest = new long[n]; // heaviest path from the node down to a leaf
        long[] bestChild = new long[n];
        int raised = 0;
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            long top = 0;
            for (int u : adj.get(v)) {
                if (u != parent[v]) {
                    top = Math.max(top, heaviest[u]);
                }
            }
            for (int u : adj.get(v)) {
                if (u != parent[v] && heaviest[u] < top) {
                    raised++; // this child's path is too light: raise the child once
                }
            }
            heaviest[v] = cost[v] + top;
        }
        return raised;
    }
}
