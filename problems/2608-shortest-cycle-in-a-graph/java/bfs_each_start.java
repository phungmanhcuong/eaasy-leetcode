class Solution {
    public int findShortestCycle(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int best = Integer.MAX_VALUE;
        for (int s = 0; s < n; s++) {
            int[] dist = new int[n];
            int[] parent = new int[n];
            Arrays.fill(dist, -1);
            dist[s] = 0;
            parent[s] = -1;
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(s);
            while (!queue.isEmpty()) {
                int v = queue.poll();
                for (int u : adj.get(v)) {
                    if (dist[u] == -1) {
                        dist[u] = dist[v] + 1;
                        parent[u] = v;
                        queue.add(u);
                    } else if (u != parent[v]) {
                        best = Math.min(best, dist[u] + dist[v] + 1); // a second way back: a cycle
                    }
                }
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
