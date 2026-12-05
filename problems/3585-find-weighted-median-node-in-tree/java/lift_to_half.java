class Solution {
    private int[][] up;
    private int[] depth;
    private long[] dist;
    private int levels;

    public int[] findMedian(int n, int[][] edges, int[][] queries) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        levels = 1;
        while ((1 << levels) < n) {
            levels++;
        }
        up = new int[levels][n];
        depth = new int[n];
        dist = new long[n];
        boolean[] seen = new boolean[n];
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        seen[0] = true;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            for (int[] e : adj.get(v)) {
                if (!seen[e[0]]) {
                    seen[e[0]] = true;
                    up[0][e[0]] = v;
                    depth[e[0]] = depth[v] + 1;
                    dist[e[0]] = dist[v] + e[1];
                    queue.add(e[0]);
                }
            }
        }
        for (int lv = 1; lv < levels; lv++) {
            for (int v = 0; v < n; v++) {
                up[lv][v] = up[lv - 1][up[lv - 1][v]];
            }
        }
        int[] res = new int[queries.length];
        for (int t = 0; t < queries.length; t++) {
            int u = queries[t][0];
            int v = queries[t][1];
            int c = lca(u, v);
            long total = dist[u] + dist[v] - 2 * dist[c];
            long toC = dist[u] - dist[c];
            if (2 * toC >= total) { // the median is on the way up from u
                int x = u;
                for (int lv = levels - 1; lv >= 0; lv--) {
                    int y = up[lv][x];
                    if (depth[y] >= depth[c] && 2 * (dist[u] - dist[y]) < total) {
                        x = y; // still short of half: keep climbing
                    }
                }
                res[t] = 2 * (dist[u] - dist[x]) >= total ? x : up[0][x];
            } else { // the median is on the way down to v
                int x = v;
                for (int lv = levels - 1; lv >= 0; lv--) {
                    int y = up[lv][x];
                    if (depth[y] >= depth[c] && 2 * (toC + dist[y] - dist[c]) >= total) {
                        x = y; // y is still far enough along: the first such node is higher
                    }
                }
                res[t] = x;
            }
        }
        return res;
    }

    private int lca(int a, int b) {
        if (depth[a] < depth[b]) {
            int t = a;
            a = b;
            b = t;
        }
        for (int lv = levels - 1; lv >= 0; lv--) {
            if (depth[a] - (1 << lv) >= depth[b]) {
                a = up[lv][a];
            }
        }
        if (a == b) {
            return a;
        }
        for (int lv = levels - 1; lv >= 0; lv--) {
            if (up[lv][a] != up[lv][b]) {
                a = up[lv][a];
                b = up[lv][b];
            }
        }
        return up[0][a];
    }
}
