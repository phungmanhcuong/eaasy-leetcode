class Solution {
    public int maxKDivisibleComponents(int n, int[][] edges, int[] values, int k) {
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
        long[] sum = new long[n];
        int pieces = 0;
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            sum[v] += values[v];
            if (sum[v] % k == 0) {
                pieces++; // cut this subtree off; it passes nothing up
            } else if (parent[v] != -1) {
                sum[parent[v]] += sum[v];
            }
        }
        return pieces;
    }
}
