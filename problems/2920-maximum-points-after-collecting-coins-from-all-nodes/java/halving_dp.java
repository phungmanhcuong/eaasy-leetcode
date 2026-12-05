class Solution {
    private static final int H = 15; // after 14 halvings every coin count (<= 10^4) is 0

    public int maximumPoints(int[][] edges, int[] coins, int k) {
        int n = coins.length;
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
        long[][] childSum = new long[n][H + 1]; // sum over children of best(child, h)
        long[][] best = new long[n][H + 1]; // best(node, h): h halvings already happened above
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            for (int h = 0; h <= H; h++) {
                long c = coins[v] >> Math.min(h, 30);
                long takeAll = c - k + childSum[v][h]; // collect with the k cost; halvings stay as they are
                long halve = (c >> 1) + childSum[v][Math.min(h + 1, H)]; // collect half; one more halving below
                best[v][h] = Math.max(takeAll, halve);
            }
            if (parent[v] != -1) {
                for (int h = 0; h <= H; h++) {
                    childSum[parent[v]][h] += best[v][h];
                }
            }
        }
        return (int) best[0][0];
    }
}
