class Solution {
    private int[] parent;

    public int makeConnected(int n, int[][] connections) {
        if (connections.length < n - 1) {
            return -1; // n computers need at least n - 1 cables
        }
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int groups = n;
        for (int[] c : connections) {
            int a = find(c[0]);
            int b = find(c[1]);
            if (a != b) {
                parent[a] = b;
                groups--; // this cable joins two groups
            }
        }
        return groups - 1; // one moved cable joins two groups
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
