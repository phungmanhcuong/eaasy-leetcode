class Solution {
    private long[] tree;
    private int n;

    public int[] treeQueries(int n, int[][] edges, int[][] queries) {
        this.n = n;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        int[] in = new int[n + 1]; // DFS entry number
        int[] out = new int[n + 1]; // last entry number inside the subtree
        int[] parent = new int[n + 1];
        long[] weightUp = new long[n + 1]; // weight of the edge to the parent
        long[] depth = new long[n + 1];
        int timer = 0;
        Deque<int[]> stack = new ArrayDeque<>(); // {node, next neighbour index}
        stack.push(new int[] {1, 0});
        parent[1] = 0;
        in[1] = ++timer;
        while (!stack.isEmpty()) {
            int[] top = stack.peek();
            int v = top[0];
            if (top[1] < adj.get(v).size()) {
                int[] e = adj.get(v).get(top[1]++);
                if (e[0] != parent[v]) {
                    parent[e[0]] = v;
                    weightUp[e[0]] = e[1];
                    depth[e[0]] = depth[v] + e[1];
                    in[e[0]] = ++timer;
                    stack.push(new int[] {e[0], 0});
                }
            } else {
                out[v] = timer;
                stack.pop();
            }
        }
        tree = new long[n + 2];
        for (int v = 1; v <= n; v++) { // start with every root distance (as a range add of one point)
            add(in[v], depth[v]);
            add(in[v] + 1, -depth[v]);
        }
        List<Integer> res = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                int child = parent[q[1]] == q[2] ? q[1] : q[2]; // the lower end of the edge
                long delta = q[3] - weightUp[child];
                weightUp[child] = q[3];
                add(in[child], delta); // everything under child moves by delta
                add(out[child] + 1, -delta);
            } else {
                res.add((int) prefix(in[q[1]]));
            }
        }
        int[] ans = new int[res.size()];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = res.get(i);
        }
        return ans;
    }

    private void add(int i, long v) {
        for (; i <= n; i += i & -i) {
            tree[i] += v;
        }
    }

    private long prefix(int i) {
        long s = 0;
        for (; i > 0; i -= i & -i) {
            s += tree[i];
        }
        return s;
    }
}
