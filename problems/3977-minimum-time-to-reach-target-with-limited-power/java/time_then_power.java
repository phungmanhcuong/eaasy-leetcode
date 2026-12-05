class Solution {
    public long[] minTimeMaxPower(int n, int[][] edges, int power, int[] cost, int source, int target) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]}); // directed
        }
        long[][] dist = new long[n][power + 1]; // fastest time to be at node with this much power left
        for (long[] row : dist) {
            Arrays.fill(row, Long.MAX_VALUE);
        }
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) ->
                a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(b[2], a[2])); // time, then more power
        dist[source][power] = 0;
        pq.add(new long[] {0, source, power});
        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            int v = (int) top[1];
            int p = (int) top[2];
            if (top[0] > dist[v][p]) {
                continue;
            }
            if (v == target) {
                return new long[] {top[0], p}; // fastest, and the most power among the fastest
            }
            if (p < cost[v]) {
                continue; // not enough power to leave v
            }
            int left = p - cost[v];
            for (int[] e : adj.get(v)) {
                long nt = top[0] + e[1];
                if (nt < dist[e[0]][left]) {
                    dist[e[0]][left] = nt;
                    pq.add(new long[] {nt, e[0], left});
                }
            }
        }
        return new long[] {-1, -1};
    }
}
