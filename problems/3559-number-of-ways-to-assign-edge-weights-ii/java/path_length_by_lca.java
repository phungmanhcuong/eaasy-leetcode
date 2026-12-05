class Solution {
    private static final long MOD = 1_000_000_007L;

    public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int levels = 1;
        while ((1 << levels) <= n) {
            levels++;
        }
        int[][] up = new int[levels][n + 1];
        int[] depth = new int[n + 1];
        boolean[] seen = new boolean[n + 1];
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(1);
        seen[1] = true;
        up[0][1] = 1;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            for (int u : adj.get(v)) {
                if (!seen[u]) {
                    seen[u] = true;
                    up[0][u] = v;
                    depth[u] = depth[v] + 1;
                    queue.add(u);
                }
            }
        }
        for (int lv = 1; lv < levels; lv++) {
            for (int v = 1; v <= n; v++) {
                up[lv][v] = up[lv - 1][up[lv - 1][v]];
            }
        }
        long[] pow2 = new long[n + 1];
        pow2[0] = 1;
        for (int i = 1; i <= n; i++) {
            pow2[i] = pow2[i - 1] * 2 % MOD;
        }
        int[] res = new int[queries.length];
        for (int t = 0; t < queries.length; t++) {
            int a = queries[t][0];
            int b = queries[t][1];
            int x = a;
            int y = b;
            if (depth[x] < depth[y]) {
                int tmp = x;
                x = y;
                y = tmp;
            }
            for (int lv = levels - 1; lv >= 0; lv--) {
                if (depth[x] - (1 << lv) >= depth[y]) {
                    x = up[lv][x];
                }
            }
            if (x != y) {
                for (int lv = levels - 1; lv >= 0; lv--) {
                    if (up[lv][x] != up[lv][y]) {
                        x = up[lv][x];
                        y = up[lv][y];
                    }
                }
                x = up[0][x];
            }
            int len = depth[a] + depth[b] - 2 * depth[x]; // edges on the path
            res[t] = len == 0 ? 0 : (int) pow2[len - 1];
        }
        return res;
    }
}
