class Solution {
    private int[] parent;
    private int[] size;

    public long countPaths(int n, int[][] edges) {
        boolean[] composite = new boolean[n + 1]; // composite[1] stays false; check prime by i >= 2
        for (int i = 2; (long) i * i <= n; i++) {
            if (!composite[i]) {
                for (int j = i * i; j <= n; j += i) {
                    composite[j] = true;
                }
            }
        }
        parent = new int[n + 1];
        size = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
            if (!isPrime(e[0], composite) && !isPrime(e[1], composite)) {
                union(e[0], e[1]); // join non-prime neighbours into one piece
            }
        }
        long total = 0;
        for (int p = 2; p <= n; p++) {
            if (!isPrime(p, composite)) {
                continue;
            }
            long before = 0; // nodes in the pieces around p seen so far
            for (int v : adj.get(p)) {
                if (!isPrime(v, composite)) {
                    long s = size[find(v)];
                    total += s + s * before; // paths ending at p, and paths through p to earlier pieces
                    before += s;
                }
            }
        }
        return total;
    }

    private boolean isPrime(int x, boolean[] composite) {
        return x >= 2 && !composite[x];
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a != b) {
            parent[a] = b;
            size[b] += size[a];
        }
    }
}
