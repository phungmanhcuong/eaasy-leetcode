class Solution {
    public long[] placedCoins(int[][] edges, int[] cost) {
        int n = cost.length;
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
        List<List<Integer>> keep = new ArrayList<>(); // up to 5 costs per subtree: 2 smallest, 3 largest
        int[] subtree = new int[n];
        for (int i = 0; i < n; i++) {
            List<Integer> own = new ArrayList<>();
            own.add(cost[i]);
            keep.add(own);
            subtree[i] = 1;
        }
        long[] res = new long[n];
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            List<Integer> vals = keep.get(v);
            Collections.sort(vals);
            if (vals.size() > 5) { // only the extremes can be in the best product
                List<Integer> trimmed = new ArrayList<>(vals.subList(0, 2));
                trimmed.addAll(vals.subList(vals.size() - 3, vals.size()));
                vals = trimmed;
                keep.set(v, vals);
            }
            if (subtree[v] < 3) {
                res[v] = 1;
            } else {
                int k = vals.size();
                long top3 = (long) vals.get(k - 1) * vals.get(k - 2) * vals.get(k - 3);
                long twoNeg = (long) vals.get(0) * vals.get(1) * vals.get(k - 1);
                res[v] = Math.max(0, Math.max(top3, twoNeg));
            }
            if (parent[v] != -1) {
                keep.get(parent[v]).addAll(vals);
                subtree[parent[v]] += subtree[v];
            }
        }
        return res;
    }
}
