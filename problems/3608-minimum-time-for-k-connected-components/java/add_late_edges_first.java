class Solution {
    private int[] parent;

    public int minTime(int n, int[][] edges, int k) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int[][] sorted = edges.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(b[2], a[2])); // latest first
        int groups = n;
        for (int[] e : sorted) {
            int a = find(e[0]);
            int b = find(e[1]);
            if (a == b) {
                continue; // joins nothing new
            }
            if (groups == k) {
                return e[2]; // keeping this edge would leave fewer than k groups
            }
            parent[a] = b;
            groups--;
        }
        return 0; // even with every edge there are at least k groups
    }

    private int find(int v) {
        while (parent[v] != v) {
            parent[v] = parent[parent[v]];
            v = parent[v];
        }
        return v;
    }
}
