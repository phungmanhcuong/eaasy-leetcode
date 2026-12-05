class Solution {
    private int[] parent;

    public boolean possibleBipartition(int n, int[][] dislikes) {
        // node x stands for "x is in group A", node x + n for "x is in group B"
        parent = new int[2 * n + 1];
        for (int i = 0; i <= 2 * n; i++) {
            parent[i] = i;
        }
        for (int[] d : dislikes) {
            int a = d[0];
            int b = d[1];
            if (find(a) == find(b)) {
                return false; // already forced into the same group
            }
            parent[find(a)] = find(b + n); // a in A  <=>  b in B
            parent[find(b)] = find(a + n); // b in A  <=>  a in B
        }
        return true;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
