class Solution {
    public long maxOutput(int n, int[][] edges, int[] price) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] parent = new int[n];
        int[] order = new int[n];
        Arrays.fill(parent, -2);
        parent[0] = -1;
        int cnt = 0;
        order[cnt++] = 0;
        for (int i = 0; i < cnt; i++) {
            for (int u : adj.get(order[i])) {
                if (parent[u] == -2) {
                    parent[u] = order[i];
                    order[cnt++] = u;
                }
            }
        }
        long[] full = new long[n]; // best path going down from v, counting its far end
        long[] cut = new long[n]; // the same, but without the far end's price
        long best = 0;
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            long a = price[v]; // v alone: the far end is v itself
            long b = 0; // v alone without its end: nothing
            for (int c : adj.get(v)) {
                if (c == parent[v]) {
                    continue;
                }
                best = Math.max(best, Math.max(a + cut[c], b + full[c])); // join two branches at v
                a = Math.max(a, full[c] + price[v]);
                b = Math.max(b, cut[c] + price[v]);
            }
            full[v] = a;
            cut[v] = b;
        }
        return best;
    }
}
