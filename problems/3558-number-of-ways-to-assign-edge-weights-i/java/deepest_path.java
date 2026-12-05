class Solution {
    public int assignEdgeWeights(int[][] edges) {
        final long mod = 1_000_000_007L;
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] depth = new int[n + 1];
        Arrays.fill(depth, -1);
        depth[1] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(1);
        int deepest = 0;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            deepest = Math.max(deepest, depth[v]);
            for (int u : adj.get(v)) {
                if (depth[u] == -1) {
                    depth[u] = depth[v] + 1;
                    queue.add(u);
                }
            }
        }
        long ans = 1;
        for (int i = 1; i < deepest; i++) {
            ans = ans * 2 % mod; // 2^(deepest - 1)
        }
        return (int) ans;
    }
}
