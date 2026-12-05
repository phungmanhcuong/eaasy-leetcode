class Solution {
    public int countRestrictedPaths(int n, int[][] edges) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        long[] dist = new long[n + 1]; // shortest distance from each node to node n
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[n] = 0;
        PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        heap.add(new long[] {0, n});
        List<Integer> order = new ArrayList<>(); // nodes from closest to farthest
        boolean[] done = new boolean[n + 1];
        while (!heap.isEmpty()) {
            long[] top = heap.poll();
            int v = (int) top[1];
            if (done[v]) {
                continue;
            }
            done[v] = true;
            order.add(v);
            for (int[] e : adj.get(v)) {
                if (dist[v] + e[1] < dist[e[0]]) {
                    dist[e[0]] = dist[v] + e[1];
                    heap.add(new long[] {dist[e[0]], e[0]});
                }
            }
        }
        long[] ways = new long[n + 1]; // restricted paths from each node to node n
        ways[n] = 1;
        for (int v : order) { // closer nodes are finished first
            for (int[] e : adj.get(v)) {
                if (dist[e[0]] < dist[v]) { // a step strictly closer to n
                    ways[v] = (ways[v] + ways[e[0]]) % 1_000_000_007;
                }
            }
        }
        return (int) ways[1];
    }
}
