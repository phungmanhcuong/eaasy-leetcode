class Solution {
    private int[] root;

    public int[] findRedundantDirectedConnection(int[][] edges) {
        int n = edges.length;
        int[] parentOf = new int[n + 1];
        int[] first = null; // the earlier edge into the node with two parents
        int[] second = null; // the later one
        for (int[] e : edges) {
            if (parentOf[e[1]] != 0) {
                first = new int[] {parentOf[e[1]], e[1]};
                second = e;
            } else {
                parentOf[e[1]] = e[0];
            }
        }
        root = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            root[i] = i;
        }
        for (int[] e : edges) {
            if (e == second) {
                continue; // pretend the later candidate is the one removed
            }
            int a = find(e[0]);
            int b = find(e[1]);
            if (a == b) {
                // a cycle remains: with two candidates the earlier one is to blame; otherwise this closing edge
                return first != null ? first : e;
            }
            root[b] = a;
        }
        return second; // removing the later candidate left a tree
    }

    private int find(int x) {
        while (root[x] != x) {
            root[x] = root[root[x]];
            x = root[x];
        }
        return x;
    }
}
