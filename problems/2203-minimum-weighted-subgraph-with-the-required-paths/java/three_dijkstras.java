class Solution {
    public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {
        List<List<int[]>> forward = new ArrayList<>();
        List<List<int[]>> backward = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            forward.add(new ArrayList<>());
            backward.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            forward.get(e[0]).add(new int[] {e[1], e[2]});
            backward.get(e[1]).add(new int[] {e[0], e[2]}); // to measure distances *to* dest
        }
        long[] a = dijkstra(forward, src1);
        long[] b = dijkstra(forward, src2);
        long[] c = dijkstra(backward, dest);
        long best = Long.MAX_VALUE;
        for (int v = 0; v < n; v++) {
            if (a[v] != Long.MAX_VALUE && b[v] != Long.MAX_VALUE && c[v] != Long.MAX_VALUE) {
                best = Math.min(best, a[v] + b[v] + c[v]); // both paths meet at v, then share the way to dest
            }
        }
        return best == Long.MAX_VALUE ? -1 : best;
    }

    private long[] dijkstra(List<List<int[]>> adj, int src) {
        long[] dist = new long[adj.size()];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        pq.add(new long[] {0, src});
        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int v = (int) cur[1];
            if (cur[0] > dist[v]) {
                continue; // an old, longer entry
            }
            for (int[] e : adj.get(v)) {
                if (cur[0] + e[1] < dist[e[0]]) {
                    dist[e[0]] = cur[0] + e[1];
                    pq.add(new long[] {dist[e[0]], e[0]});
                }
            }
        }
        return dist;
    }
}
