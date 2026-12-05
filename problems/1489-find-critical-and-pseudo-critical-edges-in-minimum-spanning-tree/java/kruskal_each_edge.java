class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        int m = edges.length;
        Integer[] order = new Integer[m];
        for (int i = 0; i < m; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> edges[a][2] - edges[b][2]); // lightest edges first
        int best = mstWeight(n, edges, order, -1, -1);
        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();
        for (int e = 0; e < m; e++) {
            if (mstWeight(n, edges, order, e, -1) > best) {
                critical.add(e); // without it the tree costs more (or cannot be built)
            } else if (mstWeight(n, edges, order, -1, e) == best) {
                pseudo.add(e); // some cheapest tree uses it, but not every one
            }
        }
        return List.of(critical, pseudo);
    }

    /** Kruskal's algorithm, skipping edge `banned` and starting with edge `forced`. */
    private int mstWeight(int n, int[][] edges, Integer[] order, int banned, int forced) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int weight = 0;
        int joined = 0;
        if (forced >= 0) {
            parent[find(parent, edges[forced][0])] = find(parent, edges[forced][1]);
            weight += edges[forced][2];
            joined++;
        }
        for (int e : order) {
            if (e == banned) {
                continue;
            }
            int a = find(parent, edges[e][0]);
            int b = find(parent, edges[e][1]);
            if (a != b) { // joins two separate parts: use it
                parent[a] = b;
                weight += edges[e][2];
                joined++;
            }
        }
        return joined == n - 1 ? weight : Integer.MAX_VALUE; // not connected: "infinitely" expensive
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
