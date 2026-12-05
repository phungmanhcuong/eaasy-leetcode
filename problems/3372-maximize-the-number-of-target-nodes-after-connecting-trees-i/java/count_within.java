class Solution {
    public int[] maxTargetNodes(int[][] edges1, int[][] edges2, int k) {
        int[] near1 = withinAll(edges1, k);
        int[] near2 = withinAll(edges2, k - 1); // the new edge already uses 1 step
        int best2 = 0;
        for (int c : near2) {
            best2 = Math.max(best2, c);
        }
        int[] res = new int[near1.length];
        for (int i = 0; i < near1.length; i++) {
            res[i] = near1[i] + best2; // connect node i to the best node of tree 2
        }
        return res;
    }

    /** For every node, how many nodes are within distance d (0 if d < 0). */
    private int[] withinAll(int[][] edges, int d) {
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] res = new int[n];
        if (d < 0) {
            return res;
        }
        for (int s = 0; s < n; s++) {
            int[] dist = new int[n];
            Arrays.fill(dist, -1);
            dist[s] = 0;
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(s);
            int count = 0;
            while (!queue.isEmpty()) {
                int v = queue.poll();
                count++;
                if (dist[v] == d) {
                    continue; // do not go further than d
                }
                for (int u : adj.get(v)) {
                    if (dist[u] == -1) {
                        dist[u] = dist[v] + 1;
                        queue.add(u);
                    }
                }
            }
            res[s] = count;
        }
        return res;
    }
}
