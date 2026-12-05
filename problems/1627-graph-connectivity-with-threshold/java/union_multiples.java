class Solution {
    private int[] parent;

    public List<Boolean> areConnected(int n, int threshold, int[][] queries) {
        parent = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            parent[i] = i;
        }
        for (int z = threshold + 1; z <= n; z++) { // every common divisor above the threshold
            for (int m = 2 * z; m <= n; m += z) {
                union(z, m); // z and its multiples share the divisor z
            }
        }
        List<Boolean> res = new ArrayList<>();
        for (int[] q : queries) {
            res.add(find(q[0]) == find(q[1]));
        }
        return res;
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
