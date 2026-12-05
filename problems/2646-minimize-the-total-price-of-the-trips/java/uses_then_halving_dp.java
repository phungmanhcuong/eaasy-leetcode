class Solution {
    public int minimumTotalPrice(int n, int[][] edges, int[] price, int[][] trips) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] parent = new int[n];
        int[] depth = new int[n];
        int[] order = new int[n];
        Arrays.fill(parent, -2);
        parent[0] = -1;
        int cnt = 0;
        order[cnt++] = 0;
        for (int i = 0; i < cnt; i++) {
            for (int u : adj.get(order[i])) {
                if (parent[u] == -2) {
                    parent[u] = order[i];
                    depth[u] = depth[order[i]] + 1;
                    order[cnt++] = u;
                }
            }
        }
        int[] uses = new int[n]; // how many trips pass each node
        for (int[] t : trips) {
            int a = t[0];
            int b = t[1];
            while (a != b) { // climb the deeper end until the two meet
                if (depth[a] >= depth[b]) {
                    uses[a]++;
                    a = parent[a];
                } else {
                    uses[b]++;
                    b = parent[b];
                }
            }
            uses[a]++; // the meeting node
        }
        int[] full = new int[n]; // best total in v's subtree if v keeps its price
        int[] half = new int[n]; // best total if v's price is halved (children must keep theirs)
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            full[v] = uses[v] * price[v];
            half[v] = uses[v] * price[v] / 2;
            for (int c : adj.get(v)) {
                if (c != parent[v]) {
                    full[v] += Math.min(full[c], half[c]);
                    half[v] += full[c];
                }
            }
        }
        return Math.min(full[0], half[0]);
    }
}
