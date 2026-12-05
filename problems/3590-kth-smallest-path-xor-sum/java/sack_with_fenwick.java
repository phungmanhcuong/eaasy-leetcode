class Solution {
    private static final int V = 1 << 17; // every XOR value is below this
    private int[] tree = new int[V + 1]; // Fenwick tree: which values are present
    private int[] count = new int[V]; // how many nodes have each value right now

    public int[] kthSmallest(int[] par, int[] vals, int[][] queries) {
        int n = par.length;
        List<List<Integer>> kids = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            kids.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            kids.get(par[i]).add(i);
        }
        int[] order = new int[n]; // BFS order: parents before children
        int len = 0;
        order[len++] = 0;
        for (int i = 0; i < len; i++) {
            for (int c : kids.get(order[i])) {
                order[len++] = c;
            }
        }
        int[] xor = new int[n];
        int[] size = new int[n];
        xor[0] = vals[0];
        for (int i = 1; i < n; i++) {
            int v = order[i];
            xor[v] = xor[par[v]] ^ vals[v];
        }
        for (int i = n - 1; i >= 0; i--) {
            int v = order[i];
            size[v] += 1;
            if (v != 0) {
                size[par[v]] += size[v];
            }
        }
        int[] heavy = new int[n]; // the child with the biggest subtree
        Arrays.fill(heavy, -1);
        for (int v = 0; v < n; v++) {
            for (int c : kids.get(v)) {
                if (heavy[v] == -1 || size[c] > size[heavy[v]]) {
                    heavy[v] = c;
                }
            }
        }
        int[] tin = new int[n]; // DFS numbering: a subtree is one block tin..tin + size - 1
        int[] euler = new int[n];
        int timer = 0;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(0);
        while (!st.isEmpty()) {
            int v = st.pop();
            tin[v] = timer;
            euler[timer++] = v;
            for (int c : kids.get(v)) {
                st.push(c);
            }
        }
        List<List<int[]>> asked = new ArrayList<>(); // queries per node: {k, index}
        for (int i = 0; i < n; i++) {
            asked.add(new ArrayList<>());
        }
        for (int t = 0; t < queries.length; t++) {
            asked.get(queries[t][0]).add(new int[] {queries[t][1], t});
        }
        int[] res = new int[queries.length];
        // frames: {node, keep, phase}; phase 0 = children not done yet, 1 = children done
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[] {0, 1, 0});
        while (!stack.isEmpty()) {
            int[] f = stack.pop();
            int v = f[0];
            if (f[2] == 0) {
                stack.push(new int[] {v, f[1], 1});
                if (heavy[v] != -1) {
                    stack.push(new int[] {heavy[v], 1, 0}); // the big child keeps its values
                }
                for (int c : kids.get(v)) {
                    if (c != heavy[v]) {
                        stack.push(new int[] {c, 0, 0}); // small children are done first and cleaned up
                    }
                }
                continue;
            }
            change(xor[v], 1);
            for (int c : kids.get(v)) {
                if (c != heavy[v]) {
                    for (int t = tin[c]; t < tin[c] + size[c]; t++) {
                        change(xor[euler[t]], 1); // add the small children's values again
                    }
                }
            }
            for (int[] q : asked.get(v)) {
                res[q[1]] = kth(q[0]);
            }
            if (f[1] == 0) {
                for (int t = tin[v]; t < tin[v] + size[v]; t++) {
                    change(xor[euler[t]], -1); // not kept: remove the whole subtree
                }
            }
        }
        return res;
    }

    private void change(int value, int d) {
        int before = count[value];
        count[value] += d;
        if ((before == 0) != (count[value] == 0)) { // present / absent switched
            int delta = count[value] > 0 ? 1 : -1;
            for (int i = value + 1; i <= V; i += i & -i) {
                tree[i] += delta;
            }
        }
    }

    /** The k-th smallest present value, or -1. */
    private int kth(int k) {
        int pos = 0;
        for (int step = V; step > 0; step >>= 1) {
            if (pos + step <= V && tree[pos + step] < k) {
                pos += step;
                k -= tree[pos];
            }
        }
        return pos < V ? pos : -1; // pos is the value (positions are value + 1)
    }
}
