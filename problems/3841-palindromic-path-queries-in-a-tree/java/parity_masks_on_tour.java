class Solution {
    private int[] fen; // Fenwick tree over Euler-tour positions, XOR instead of sum
    private int n;

    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        this.n = n;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        final int LOG = 17;
        int[][] up = new int[LOG][n];
        int[] depth = new int[n];
        int[] tin = new int[n];
        int[] tout = new int[n];
        int[] base = new int[n]; // letter parity mask of the root-to-node path, before updates
        char[] ch = s.toCharArray();
        // iterative DFS for entry/exit times
        int[] stack = new int[n];
        int[] next = new int[n]; // how many neighbours of the node were already looked at
        boolean[] seen = new boolean[n];
        int top = 0;
        int timer = 0;
        stack[top++] = 0;
        seen[0] = true;
        base[0] = 1 << (ch[0] - 'a');
        tin[0] = timer++;
        while (top > 0) {
            int v = stack[top - 1];
            if (next[v] < adj.get(v).size()) {
                int u = adj.get(v).get(next[v]++);
                if (!seen[u]) {
                    seen[u] = true;
                    up[0][u] = v;
                    depth[u] = depth[v] + 1;
                    base[u] = base[v] ^ (1 << (ch[u] - 'a'));
                    tin[u] = timer++;
                    stack[top++] = u;
                }
            } else {
                tout[v] = timer - 1; // the subtree of v is tin[v] .. tout[v]
                top--;
            }
        }
        for (int j = 1; j < LOG; j++) {
            for (int v = 0; v < n; v++) {
                up[j][v] = up[j - 1][up[j - 1][v]];
            }
        }
        fen = new int[n + 2];
        List<Boolean> res = new ArrayList<>();
        for (String q : queries) {
            String[] p = q.split(" ");
            int u = Integer.parseInt(p[1]);
            if (p[0].equals("update")) {
                char c = p[2].charAt(0);
                int delta = (1 << (ch[u] - 'a')) ^ (1 << (c - 'a'));
                ch[u] = c;
                if (delta != 0) { // every path through u's subtree changes by delta
                    add(tin[u], delta);
                    add(tout[u] + 1, delta);
                }
            } else {
                int v = Integer.parseInt(p[2]);
                int l = lca(u, v, up, depth, LOG);
                int mask = base[u] ^ get(tin[u]) ^ base[v] ^ get(tin[v]) ^ (1 << (ch[l] - 'a')); // lca counted once
                res.add(Integer.bitCount(mask) <= 1); // at most one letter with an odd count
            }
        }
        return res;
    }

    private void add(int i, int delta) { // XOR delta into every position from i on
        for (i++; i <= n + 1; i += i & -i) {
            fen[i] ^= delta;
        }
    }

    private int get(int i) { // total change at position i
        int r = 0;
        for (i++; i > 0; i -= i & -i) {
            r ^= fen[i];
        }
        return r;
    }

    private int lca(int a, int b, int[][] up, int[] depth, int LOG) {
        if (depth[a] < depth[b]) {
            int t = a;
            a = b;
            b = t;
        }
        for (int j = LOG - 1; j >= 0; j--) {
            if (depth[a] - (1 << j) >= depth[b]) {
                a = up[j][a];
            }
        }
        if (a == b) {
            return a;
        }
        for (int j = LOG - 1; j >= 0; j--) {
            if (up[j][a] != up[j][b]) {
                a = up[j][a];
                b = up[j][b];
            }
        }
        return up[0][a];
    }
}
