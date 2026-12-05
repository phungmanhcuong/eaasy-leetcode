class Solution {
    public int shortestPath(int n, int[][] edges, String labels, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]}); // directed
        }
        long[] dist = new long[n * (k + 1)]; // state = node * (k + 1) + run length
        Arrays.fill(dist, Long.MAX_VALUE);
        int start = 0 * (k + 1) + 1;
        dist[start] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[] {0, start});
        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            int state = (int) top[1];
            if (top[0] > dist[state]) {
                continue;
            }
            int v = state / (k + 1);
            int run = state % (k + 1);
            if (v == n - 1) {
                return (int) top[0]; // the first time we reach the end is the cheapest
            }
            for (int[] e : adj.get(v)) {
                int u = e[0];
                int nextRun = labels.charAt(u) == labels.charAt(v) ? run + 1 : 1;
                if (nextRun > k) {
                    continue; // too many equal labels in a row
                }
                int ns = u * (k + 1) + nextRun;
                long nd = top[0] + e[1];
                if (nd < dist[ns]) {
                    dist[ns] = nd;
                    pq.add(new long[] {nd, ns});
                }
            }
        }
        return -1;
    }
}
