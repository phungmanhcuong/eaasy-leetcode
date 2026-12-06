/** Groups that can be merged; find and union in almost O(1). */
final class UnionFind {
    private final int[] parent;
    private final int[] size;
    int groups;

    UnionFind(int n) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        groups = n;
    }

    int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path halving keeps trees flat
            x = parent[x];
        }
        return x;
    }

    boolean union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a == b) {
            return false; // already together
        }
        if (size[a] < size[b]) {
            int t = a;
            a = b;
            b = t; // hang the smaller tree under the bigger one
        }
        parent[b] = a;
        size[a] += size[b];
        groups--;
        return true;
    }
}
