class Solution {
    public long maximizeSumOfWeights(int[][] edges, int k) {
        int n = edges.length + 1;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        int[] order = new int[n]; // BFS order: parents before children
        int[] parent = new int[n];
        int[] parentW = new int[n];
        Arrays.fill(parent, -1);
        boolean[] seen = new boolean[n];
        int len = 0;
        order[len++] = 0;
        seen[0] = true;
        for (int i = 0; i < len; i++) {
            for (int[] e : adj.get(order[i])) {
                if (!seen[e[0]]) {
                    seen[e[0]] = true;
                    parent[e[0]] = order[i];
                    parentW[e[0]] = e[1];
                    order[len++] = e[0];
                }
            }
        }
        long[] keep = new long[n]; // best if the edge to the parent is kept (room for k - 1 children)
        long[] drop = new long[n]; // best if it is dropped (room for k children)
        List<List<Long>> gains = new ArrayList<>();
        long[] base = new long[n];
        for (int i = 0; i < n; i++) {
            gains.add(new ArrayList<>());
        }
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            List<Long> g = gains.get(v);
            g.sort(Collections.reverseOrder());
            long sum = base[v];
            long sumK = sum;
            long sumK1 = sum;
            for (int t = 0; t < g.size() && g.get(t) > 0; t++) { // the best positive gains
                if (t < k) {
                    sumK += g.get(t);
                }
                if (t < k - 1) {
                    sumK1 += g.get(t);
                }
            }
            drop[v] = sumK;
            keep[v] = sumK1;
            int p = parent[v];
            if (p != -1) {
                base[p] += drop[v]; // by default the child edge is dropped
                gains.get(p).add(parentW[v] + keep[v] - drop[v]); // what keeping it adds
            }
        }
        return drop[0];
    }
}
