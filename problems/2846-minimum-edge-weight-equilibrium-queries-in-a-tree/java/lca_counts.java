class Solution {
    public int[] minOperationsQueries(int n, int[][] edges, int[][] queries) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        int levels = 1;
        while ((1 << levels) < n) {
            levels++;
        }
        int[][] up = new int[levels][n]; // up[j][v]: the 2^j-th ancestor of v
        int[] depth = new int[n];
        int[][] cnt = new int[n][27]; // cnt[v][w]: edges of weight w on the path root -> v
        boolean[] seen = new boolean[n];
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        seen[0] = true;
        while (!queue.isEmpty()) { // BFS from the root fills parents, depths and counts
            int v = queue.poll();
            for (int[] e : adj.get(v)) {
                int u = e[0];
                if (!seen[u]) {
                    seen[u] = true;
                    up[0][u] = v;
                    depth[u] = depth[v] + 1;
                    cnt[u] = cnt[v].clone();
                    cnt[u][e[1]]++;
                    queue.add(u);
                }
            }
        }
        for (int j = 1; j < levels; j++) {
            for (int v = 0; v < n; v++) {
                up[j][v] = up[j - 1][up[j - 1][v]];
            }
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int a = queries[q][0];
            int b = queries[q][1];
            int lca = lca(a, b, up, depth, levels);
            int length = depth[a] + depth[b] - 2 * depth[lca];
            int most = 0;
            for (int w = 1; w <= 26; w++) {
                most = Math.max(most, cnt[a][w] + cnt[b][w] - 2 * cnt[lca][w]); // edges of weight w on the path
            }
            res[q] = length - most; // keep the most common weight, change the rest
        }
        return res;
    }

    private int lca(int a, int b, int[][] up, int[] depth, int levels) {
        if (depth[a] < depth[b]) {
            int t = a;
            a = b;
            b = t;
        }
        for (int j = levels - 1; j >= 0; j--) {
            if (depth[a] - (1 << j) >= depth[b]) {
                a = up[j][a]; // lift a to b's depth
            }
        }
        if (a == b) {
            return a;
        }
        for (int j = levels - 1; j >= 0; j--) {
            if (up[j][a] != up[j][b]) {
                a = up[j][a];
                b = up[j][b];
            }
        }
        return up[0][a];
    }
}
