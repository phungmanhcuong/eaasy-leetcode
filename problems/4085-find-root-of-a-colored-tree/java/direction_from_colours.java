class Solution {
    public int findColoredRoot(int[][] edges, String colors) {
        int n = colors.length();
        int[] in = new int[n]; // edges pointing into each node (from its parent)
        int[] degree = new int[n];
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            degree[u]++;
            degree[v]++;
            if (next(colors.charAt(u)) == colors.charAt(v)) {
                in[v]++; // u must be v's parent
            } else if (next(colors.charAt(v)) == colors.charAt(u)) {
                in[u]++; // v must be u's parent
            } else {
                return -1; // no root makes this edge fit the colour pattern
            }
        }
        int root = -1;
        for (int i = 0; i < n; i++) {
            if (in[i] == 0) {
                if (root != -1) {
                    return -1; // two nodes without a parent
                }
                root = i;
            } else if (in[i] > 1) {
                return -1; // two parents
            }
        }
        return root != -1 && degree[root] <= 2 ? root : -1; // the root's neighbours are all its children
    }

    private char next(char c) {
        return c == 'R' ? 'B' : c == 'B' ? 'W' : 'R';
    }
}
