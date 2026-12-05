class Solution {
    public int[] timeTaken(int[][] edges) {
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] order = new int[n]; // BFS order: parents before children
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        boolean[] seen = new boolean[n];
        int size = 0;
        order[size++] = 0;
        seen[0] = true;
        for (int i = 0; i < size; i++) {
            for (int u : adj.get(order[i])) {
                if (!seen[u]) {
                    seen[u] = true;
                    parent[u] = order[i];
                    order[size++] = u;
                }
            }
        }
        int[] best1 = new int[n]; // longest path going down from v
        int[] best2 = new int[n]; // second longest, through a different child
        int[] via = new int[n]; // the child that gives best1
        Arrays.fill(via, -1);
        for (int i = n - 1; i >= 0; i--) {
            int v = order[i];
            int p = parent[v];
            if (p == -1) {
                continue;
            }
            int len = best1[v] + cost(v); // step from p into v, then go down
            if (len > best1[p]) {
                best2[p] = best1[p];
                best1[p] = len;
                via[p] = v;
            } else if (len > best2[p]) {
                best2[p] = len;
            }
        }
        int[] up = new int[n]; // longest path that starts at v and first goes to its parent
        for (int i = 1; i < n; i++) {
            int v = order[i];
            int p = parent[v];
            int fromP = Math.max(up[p], via[p] == v ? best2[p] : best1[p]); // p's best path not using v
            up[v] = cost(p) + fromP;
        }
        int[] res = new int[n];
        for (int v = 0; v < n; v++) {
            res[v] = Math.max(best1[v], up[v]);
        }
        return res;
    }

    private int cost(int v) {
        return v % 2 == 1 ? 1 : 2; // odd nodes are marked 1 step later, even nodes 2
    }
}
