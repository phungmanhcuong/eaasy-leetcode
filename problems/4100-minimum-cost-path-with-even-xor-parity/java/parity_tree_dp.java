class Solution {
    public int minActivationCost(int[][] edges, int[] values) {
        int n = values.length;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        int[] bit = new int[n]; // 1 if the value has an odd number of 1-bits
        for (int i = 0; i < n; i++) {
            bit[i] = Integer.bitCount(values[i]) & 1;
        }
        int[] parent = new int[n];
        long[] up = new long[n]; // cost of the edge to the parent
        int[] rootPar = new int[n]; // XOR of bits from the root down to the node
        int[] order = new int[n];
        int len = 0;
        Arrays.fill(parent, -1);
        boolean[] seen = new boolean[n];
        order[len++] = 0;
        seen[0] = true;
        rootPar[0] = bit[0];
        for (int i = 0; i < len; i++) {
            int v = order[i];
            for (int[] e : adj.get(v)) {
                if (!seen[e[0]]) {
                    seen[e[0]] = true;
                    parent[e[0]] = v;
                    up[e[0]] = e[1];
                    rootPar[e[0]] = rootPar[v] ^ bit[e[0]];
                    order[len++] = e[0];
                }
            }
        }
        final long inf = Long.MAX_VALUE / 4;
        long[][] down = new long[n][2]; // cheapest distance from v to a subtree node with root-path parity p
        for (long[] row : down) {
            Arrays.fill(row, inf);
        }
        long best = inf;
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            long[] cur = {inf, inf};
            cur[rootPar[v]] = 0; // v itself
            for (int[] e : adj.get(v)) {
                int c = e[0];
                if (c == parent[v]) {
                    continue;
                }
                for (int pc = 0; pc < 2; pc++) {
                    if (down[c][pc] >= inf) {
                        continue;
                    }
                    long dc = down[c][pc] + e[1];
                    int need = pc ^ bit[v]; // path parity = pc ^ pp ^ bit[v] must be 0
                    if (cur[need] < inf) {
                        best = Math.min(best, dc + cur[need]);
                    }
                }
                for (int pc = 0; pc < 2; pc++) {
                    if (down[c][pc] < inf) {
                        cur[pc] = Math.min(cur[pc], down[c][pc] + e[1]);
                    }
                }
            }
            down[v] = cur;
        }
        return best >= inf ? -1 : (int) Math.min(best, Integer.MAX_VALUE);
    }
}
