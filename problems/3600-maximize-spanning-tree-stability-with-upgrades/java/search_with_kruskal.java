class Solution {
    private int[] parent;

    public int maxStability(int n, int[][] edges, int k) {
        parent = new int[n]; // first: required edges alone must not form a cycle
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int[] e : edges) {
            if (e[3] == 1 && !union(e[0], e[1])) {
                return -1;
            }
        }
        int lo = 0;
        int hi = 200_000; // doubled strengths are at most this
        if (!works(n, edges, k, 0)) {
            return -1; // cannot even connect everything
        }
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            if (works(n, edges, k, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    /** Can we build a spanning tree with every edge at least x, using at most k upgrades? */
    private boolean works(int n, int[][] edges, int k, int x) {
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int parts = n;
        for (int[] e : edges) {
            if (e[3] == 1) {
                if (e[2] < x) {
                    return false; // a required edge is too weak and cannot be upgraded
                }
                union(e[0], e[1]);
                parts--;
            }
        }
        for (int[] e : edges) {
            if (e[3] == 0 && e[2] >= x && union(e[0], e[1])) {
                parts--; // strong enough without an upgrade
            }
        }
        int used = 0;
        for (int[] e : edges) {
            if (e[3] == 0 && e[2] < x && 2 * e[2] >= x && union(e[0], e[1])) {
                parts--;
                used++; // needs an upgrade
            }
        }
        return parts == 1 && used <= k;
    }

    private int find(int v) {
        while (parent[v] != v) {
            parent[v] = parent[parent[v]];
            v = parent[v];
        }
        return v;
    }

    private boolean union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) {
            return false;
        }
        parent[ra] = rb;
        return true;
    }
}
