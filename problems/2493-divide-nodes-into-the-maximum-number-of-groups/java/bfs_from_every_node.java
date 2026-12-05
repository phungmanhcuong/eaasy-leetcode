class Solution {
    public int magnificentSets(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] part = new int[n + 1]; // which connected part each node is in
        int parts = 0;
        for (int s = 1; s <= n; s++) {
            if (part[s] == 0) {
                parts++;
                Deque<Integer> q = new ArrayDeque<>();
                q.add(s);
                part[s] = parts;
                while (!q.isEmpty()) {
                    for (int u : adj.get(q.poll())) {
                        if (part[u] == 0) {
                            part[u] = parts;
                            q.add(u);
                        }
                    }
                }
            }
        }
        int[] best = new int[parts + 1]; // the most groups found for each part
        for (int s = 1; s <= n; s++) {
            int levels = levelsFrom(s, adj, n);
            if (levels < 0) {
                return -1; // an odd cycle: neighbours would need the same group
            }
            best[part[s]] = Math.max(best[part[s]], levels);
        }
        int total = 0;
        for (int p = 1; p <= parts; p++) {
            total += best[p];
        }
        return total;
    }

    /** Number of BFS levels from s, or -1 if two neighbours land on the same level. */
    private int levelsFrom(int s, List<List<Integer>> adj, int n) {
        int[] level = new int[n + 1];
        Arrays.fill(level, -1);
        level[s] = 0;
        Deque<Integer> q = new ArrayDeque<>();
        q.add(s);
        int deepest = 0;
        while (!q.isEmpty()) {
            int v = q.poll();
            for (int u : adj.get(v)) {
                if (level[u] == -1) {
                    level[u] = level[v] + 1;
                    deepest = Math.max(deepest, level[u]);
                    q.add(u);
                } else if (level[u] == level[v]) {
                    return -1;
                }
            }
        }
        return deepest + 1;
    }
}
