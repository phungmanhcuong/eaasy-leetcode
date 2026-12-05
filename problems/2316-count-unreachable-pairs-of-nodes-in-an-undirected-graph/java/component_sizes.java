class Solution {
    private int[] parent;

    public long countPairs(int n, int[][] edges) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int[] e : edges) {
            parent[find(e[0])] = find(e[1]);
        }
        long[] size = new long[n];
        for (int i = 0; i < n; i++) {
            size[find(i)]++;
        }
        long pairs = 0;
        long seen = 0; // nodes in the groups already counted
        for (long s : size) {
            pairs += s * seen; // every node here pairs with every node in an earlier group
            seen += s;
        }
        return pairs;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
