class Solution {
    public int specialNodes(int n, int[][] edges, int x, int y, int z) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] dx = bfs(adj, x);
        int[] dy = bfs(adj, y);
        int[] dz = bfs(adj, z);
        int count = 0;
        for (int u = 0; u < n; u++) {
            long[] d = {dx[u], dy[u], dz[u]};
            Arrays.sort(d);
            if (d[0] * d[0] + d[1] * d[1] == d[2] * d[2]) {
                count++;
            }
        }
        return count;
    }

    private int[] bfs(List<List<Integer>> adj, int s) {
        int[] dist = new int[adj.size()];
        Arrays.fill(dist, -1);
        dist[s] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(s);
        while (!queue.isEmpty()) {
            int v = queue.poll();
            for (int u : adj.get(v)) {
                if (dist[u] == -1) {
                    dist[u] = dist[v] + 1;
                    queue.add(u);
                }
            }
        }
        return dist;
    }
}
