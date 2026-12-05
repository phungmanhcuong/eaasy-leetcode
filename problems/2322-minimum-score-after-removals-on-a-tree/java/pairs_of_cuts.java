class Solution {
    public int minimumScore(int[] nums, int[][] edges) {
        int n = nums.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] xor = new int[n]; // XOR of each subtree
        int[] in = new int[n]; // entry and exit times: u is an ancestor of v when in[u] <= in[v] && out[v] <= out[u]
        int[] out = new int[n];
        int[] parent = new int[n];
        int[] order = new int[n];
        int timer = 0;
        int k = 0;
        Arrays.fill(parent, -2);
        parent[0] = -1;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        while (!stack.isEmpty()) { // preorder without recursion
            int v = stack.pop();
            in[v] = timer++;
            order[k++] = v;
            for (int u : adj.get(v)) {
                if (parent[u] == -2) {
                    parent[u] = v;
                    stack.push(u);
                }
            }
        }
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            xor[v] ^= nums[v];
            out[v] = Math.max(out[v], in[v]);
            if (parent[v] >= 0) {
                xor[parent[v]] ^= xor[v];
                out[parent[v]] = Math.max(out[parent[v]], out[v]);
            }
        }
        int total = xor[0];
        int best = Integer.MAX_VALUE;
        for (int u = 1; u < n; u++) { // cut the edge above u
            for (int v = u + 1; v < n; v++) { // and the edge above v
                int a;
                int b;
                int c;
                if (in[u] <= in[v] && out[v] <= out[u]) { // v is inside u's subtree
                    a = xor[v];
                    b = xor[u] ^ xor[v];
                    c = total ^ xor[u];
                } else if (in[v] <= in[u] && out[u] <= out[v]) { // u is inside v's subtree
                    a = xor[u];
                    b = xor[v] ^ xor[u];
                    c = total ^ xor[v];
                } else { // two separate subtrees
                    a = xor[u];
                    b = xor[v];
                    c = total ^ xor[u] ^ xor[v];
                }
                best = Math.min(best, Math.max(a, Math.max(b, c)) - Math.min(a, Math.min(b, c)));
            }
        }
        return best;
    }
}
