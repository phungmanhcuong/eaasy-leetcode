class Solution {
    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            if (i + 1 < n) {
                adj.get(i).add(i + 1); // the road to the next city
            }
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            adj.get(queries[q][0]).add(queries[q][1]);
            int[] dist = new int[n];
            Arrays.fill(dist, -1);
            dist[0] = 0;
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(0);
            while (!queue.isEmpty()) {
                int v = queue.poll();
                for (int u : adj.get(v)) {
                    if (dist[u] == -1) {
                        dist[u] = dist[v] + 1;
                        queue.add(u);
                    }
                }
            }
            res[q] = dist[n - 1];
        }
        return res;
    }
}
