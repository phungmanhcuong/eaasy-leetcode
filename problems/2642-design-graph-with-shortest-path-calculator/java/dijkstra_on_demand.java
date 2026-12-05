class Graph {
    private final List<List<int[]>> adj = new ArrayList<>();

    public Graph(int n, int[][] edges) {
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            addEdge(e);
        }
    }

    public void addEdge(int[] edge) {
        adj.get(edge[0]).add(new int[] {edge[1], edge[2]}); // directed
    }

    public int shortestPath(int node1, int node2) {
        int[] dist = new int[adj.size()];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[node1] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[] {0, node1});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int v = cur[1];
            if (v == node2) {
                return cur[0]; // the first time it leaves the heap, its distance is final
            }
            if (cur[0] > dist[v]) {
                continue;
            }
            for (int[] e : adj.get(v)) {
                if (cur[0] + e[1] < dist[e[0]]) {
                    dist[e[0]] = cur[0] + e[1];
                    pq.add(new int[] {dist[e[0]], e[0]});
                }
            }
        }
        return -1;
    }
}
