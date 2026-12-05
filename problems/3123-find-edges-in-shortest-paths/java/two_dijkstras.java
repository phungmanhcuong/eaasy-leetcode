class Solution {
    public boolean[] findAnswer(int n, int[][] edges) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        long[] fromStart = dijkstra(adj, 0, n);
        long[] fromEnd = dijkstra(adj, n - 1, n);
        long best = fromStart[n - 1];
        boolean[] res = new boolean[edges.length];
        if (best == Long.MAX_VALUE) {
            return res; // no path at all
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            long w = edges[i][2];
            res[i] = (fromStart[u] != Long.MAX_VALUE && fromEnd[v] != Long.MAX_VALUE && fromStart[u] + w + fromEnd[v] == best)
                    || (fromStart[v] != Long.MAX_VALUE && fromEnd[u] != Long.MAX_VALUE && fromStart[v] + w + fromEnd[u] == best);
        }
        return res;
    }

    private long[] dijkstra(List<List<int[]>> adj, int src, int n) {
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        heap.add(new long[] {0, src});
        while (!heap.isEmpty()) {
            long[] cur = heap.poll();
            int v = (int) cur[1];
            if (cur[0] > dist[v]) {
                continue;
            }
            for (int[] e : adj.get(v)) {
                long nd = cur[0] + e[1];
                if (nd < dist[e[0]]) {
                    dist[e[0]] = nd;
                    heap.add(new long[] {nd, e[0]});
                }
            }
        }
        return dist;
    }
}
