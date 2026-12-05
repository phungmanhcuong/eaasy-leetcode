class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] t : times) {
            adj.get(t[0]).add(new int[] {t[1], t[2]});
        }
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0])); // {distance, node}
        heap.add(new int[] {0, k});
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            int d = cur[0];
            int u = cur[1];
            if (d > dist[u]) {
                continue; // an outdated entry: u was already settled with a smaller distance
            }
            for (int[] e : adj.get(u)) {
                if (d + e[1] < dist[e[0]]) {
                    dist[e[0]] = d + e[1];
                    heap.add(new int[] {dist[e[0]], e[0]});
                }
            }
        }
        int latest = 0;
        for (int v = 1; v <= n; v++) {
            if (dist[v] == Integer.MAX_VALUE) {
                return -1; // some node never receives the signal
            }
            latest = Math.max(latest, dist[v]);
        }
        return latest;
    }
}
