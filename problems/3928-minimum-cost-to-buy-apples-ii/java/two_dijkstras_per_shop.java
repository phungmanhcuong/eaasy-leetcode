class Solution {
    public long[] minCost(int n, int[] prices, int[][] roads) {
        List<List<long[]>> adj = new ArrayList<>(); // {to, cost, cost * tax}
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] r : roads) {
            long loaded = (long) r[2] * r[3];
            adj.get(r[0]).add(new long[] {r[1], r[2], loaded});
            adj.get(r[1]).add(new long[] {r[0], r[2], loaded});
        }
        long[] ans = new long[n];
        for (int i = 0; i < n; i++) {
            long[] out = dijkstra(adj, n, i, 1); // going out empty
            long[] back = dijkstra(adj, n, i, 2); // coming back loaded (two-way roads: same as going there)
            long best = prices[i];
            for (int j = 0; j < n; j++) {
                if (out[j] < Long.MAX_VALUE && back[j] < Long.MAX_VALUE) {
                    best = Math.min(best, out[j] + prices[j] + back[j]);
                }
            }
            ans[i] = best;
        }
        return ans;
    }

    private long[] dijkstra(List<List<long[]>> adj, int n, int src, int field) {
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[] {0, src});
        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            int v = (int) top[1];
            if (top[0] > dist[v]) {
                continue;
            }
            for (long[] e : adj.get(v)) {
                int u = (int) e[0];
                long nd = top[0] + e[field];
                if (nd < dist[u]) {
                    dist[u] = nd;
                    pq.add(new long[] {nd, u});
                }
            }
        }
        return dist;
    }
}
