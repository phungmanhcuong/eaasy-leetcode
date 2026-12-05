class Solution {
    public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
        int n = amount.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] parent = new int[n];
        int[] depth = new int[n]; // Alice's arrival time at each node
        int[] order = new int[n];
        Arrays.fill(parent, -2);
        parent[0] = -1;
        int k = 0;
        order[k++] = 0;
        for (int i = 0; i < k; i++) {
            int v = order[i];
            for (int u : adj.get(v)) {
                if (parent[u] == -2) {
                    parent[u] = v;
                    depth[u] = depth[v] + 1;
                    order[k++] = u;
                }
            }
        }
        int[] bobTime = new int[n];
        Arrays.fill(bobTime, Integer.MAX_VALUE); // Bob never visits most nodes
        for (int v = bob, t = 0; v != -1; v = parent[v], t++) {
            bobTime[v] = t; // Bob walks straight up to the root
        }
        int[] profit = new int[n]; // Alice's best total on reaching each node
        int best = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) { // parents before children
            int v = order[i];
            int gain = depth[v] < bobTime[v] ? amount[v] : depth[v] == bobTime[v] ? amount[v] / 2 : 0;
            profit[v] = (parent[v] >= 0 ? profit[parent[v]] : 0) + gain;
            if (v != 0 && adj.get(v).size() == 1) {
                best = Math.max(best, profit[v]); // a leaf: Alice stops here
            }
        }
        return best;
    }
}
