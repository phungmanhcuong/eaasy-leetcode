class Solution {
    private int[] parent;

    public int[] minimumCost(int n, int[][] edges, int[][] query) {
        parent = new int[n];
        int[] and = new int[n]; // AND of all edges in the group (only valid at the root)
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            and[i] = -1; // all bits set: no edge yet
        }
        for (int[] e : edges) {
            int a = find(e[0]);
            int b = find(e[1]);
            if (a != b) {
                parent[a] = b;
                and[b] &= and[a];
            }
            and[b] &= e[2]; // this edge belongs to the group
        }
        int[] res = new int[query.length];
        for (int q = 0; q < query.length; q++) {
            int s = query[q][0];
            int t = query[q][1];
            if (s == t) {
                res[q] = 0;
            } else if (find(s) != find(t)) {
                res[q] = -1; // no walk at all
            } else {
                res[q] = and[find(s)]; // walk over every edge of the group
            }
        }
        return res;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
