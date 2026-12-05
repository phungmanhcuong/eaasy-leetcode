class Solution {
    private int[][] up;
    private int[] depth;
    private long[] dist;
    private int levels;

    public int[] minimumWeight(int[][] edges, int[][] queries) {
        int n = edges.length + 1;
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
            int a = queries[t][0];
            int b = queries[t][1];
            int c = queries[t][2];
            long sum = between(a, b) + between(b, c) + between(a, c);
            res[t] = (int) (sum / 2); // every edge of the joining tree is counted twice
        }
        return res;
    }

    private long between(int a, int b) {
        return dist[a] + dist[b] - 2 * dist[lca(a, b)];
    }

    private int lca(int a, int b) {
        if (depth[a] < depth[b]) {
            int t = a;
            a = b;
            b = t;
        }
        for (int lv = levels - 1; lv >= 0; lv--) {
            if (depth[a] - (1 << lv) >= depth[b]) {
                a = up[lv][a]; // lift a to b's depth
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
