class Solution {
    private int[] parent;

    public boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int[][] edges = edgeList.clone();
        Arrays.sort(edges, (a, b) -> a[2] - b[2]); // shortest edges first
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> queries[a][2] - queries[b][2]); // smallest limits first
        boolean[] res = new boolean[queries.length];
        int e = 0;
        for (int qi : order) {
            int limit = queries[qi][2];
            while (e < edges.length && edges[e][2] < limit) { // every edge allowed for this limit
                parent[find(edges[e][0])] = find(edges[e][1]);
                e++;
            }
            res[qi] = find(queries[qi][0]) == find(queries[qi][1]);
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
