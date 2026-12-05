class Solution {
    private int[] parent;
    private int[] parity; // label of a node XOR label of its parent

    public int numberOfEdgesAdded(int n, int[][] edges) {
        parent = new int[n];
        parity = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int added = 0;
        for (int[] e : edges) {
            int ru = find(e[0]);
            int rv = find(e[1]);
            int pu = parity[e[0]]; // label of u relative to its root (after find)
            int pv = parity[e[1]];
            if (ru == rv) {
                if ((pu ^ pv) == e[2]) {
                    added++; // every new cycle stays even
                }
            } else {
                parent[ru] = rv;
                parity[ru] = pu ^ pv ^ e[2]; // choose the labels so this edge fits
                added++;
            }
        }
        return added;
    }

    private int find(int x) { // also makes parity[x] relative to the root
        if (parent[x] == x) {
            return x;
        }
        int root = find(parent[x]);
        parity[x] ^= parity[parent[x]];
        parent[x] = root;
        return root;
    }
}
