class Solution {
    public int maxNumEdgesToRemove(int n, int[][] edges) {
        int[] alice = new int[n + 1];
        int[] bob = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            alice[i] = i;
            bob[i] = i;
        }
        int used = 0;
        int aliceParts = n;
        int bobParts = n;
        for (int[] e : edges) { // shared edges first: one of them can replace an edge for each person
            if (e[0] == 3) {
                boolean a = union(alice, e[1], e[2]);
                boolean b = union(bob, e[1], e[2]);
                if (a || b) {
                    used++;
                }
                aliceParts -= a ? 1 : 0;
                bobParts -= b ? 1 : 0;
            }
        }
        for (int[] e : edges) {
            if (e[0] == 1 && union(alice, e[1], e[2])) {
                used++;
                aliceParts--;
            } else if (e[0] == 2 && union(bob, e[1], e[2])) {
                used++;
                bobParts--;
            }
        }
        if (aliceParts != 1 || bobParts != 1) {
            return -1; // someone cannot reach every node
        }
        return edges.length - used;
    }

    private boolean union(int[] parent, int a, int b) {
        int ra = find(parent, a);
        int rb = find(parent, b);
        if (ra == rb) {
            return false; // already connected: this edge is not needed
        }
        parent[ra] = rb;
        return true;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
