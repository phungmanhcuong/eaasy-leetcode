class Solution {
    public int minimumDiameterAfterMerge(int[][] edges1, int[][] edges2) {
        int d1 = diameter(edges1);
        int d2 = diameter(edges2);
        int across = (d1 + 1) / 2 + (d2 + 1) / 2 + 1; // centre to far end, the new edge, centre to far end
        return Math.max(across, Math.max(d1, d2));
    }

    private int diameter(int[][] edges) {
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] first = bfs(adj, 0); // the farthest node from any node is one end of a longest path
        int[] second = bfs(adj, first[0]);
        return second[1];
    }

    /** {farthest node, its distance} from start. */
    private int[] bfs(List<List<Integer>> adj, int start) {
        int n = adj.size();
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        dist[start] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        int far = start;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            if (dist[v] > dist[far]) {
                far = v;
            }
            for (int u : adj.get(v)) {
                if (dist[u] == -1) {
                    dist[u] = dist[v] + 1;
                    queue.add(u);
                }
            }
        }
        return new int[] {far, dist[far]};
    }
}
