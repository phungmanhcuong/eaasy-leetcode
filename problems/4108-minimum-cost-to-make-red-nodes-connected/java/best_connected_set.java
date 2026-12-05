class Solution {
    public long minCost(int n, String colors, int[][] edges) {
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
        Arrays.fill(parent, -1);
        int len = 0;
        order[len++] = 0;
        boolean[] seen = new boolean[n];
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
        long[] size = new long[n];
        long[] best = new long[n]; // smallest change over connected sets whose top node is v
        long allBlue = 0; // cost of making every red node blue
        long bestChange = 0; // the empty set: no red nodes at all
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            size[v] += 1;
            if (parent[v] >= 0) {
                size[parent[v]] += size[v];
            }
        }
        for (int i = n - 1; i >= 0; i--) {
            int v = order[i];
            boolean red = colors.charAt(v) == 'R';
            if (red) {
                allBlue += size[v];
            }
            long change = red ? -size[v] : size[v]; // keeping v in the red set
            for (int u : adj.get(v)) {
                if (u != parent[v] && best[u] < 0) {
                    change += best[u]; // add a child's part only if it helps
                }
            }
            best[v] = change;
            bestChange = Math.min(bestChange, change);
        }
        return allBlue + bestChange;
    }
}
