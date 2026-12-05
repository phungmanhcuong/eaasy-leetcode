class Solution {
    private int[] tree; // maximum height in the node's range
    private int[] lazy; // pending assignment for the whole range (0: none)

    public List<Integer> fallingSquares(int[][] positions) {
        // compress the coordinates that matter: the first and the last unit column of each square
        TreeSet<Integer> points = new TreeSet<>();
        for (int[] p : positions) {
            points.add(p[0]);
            points.add(p[0] + p[1] - 1);
        }
        Map<Integer, Integer> index = new HashMap<>();
        for (int x : points) {
            index.put(x, index.size());
        }
        int m = index.size();
        tree = new int[4 * m];
        lazy = new int[4 * m];
        List<Integer> res = new ArrayList<>();
        int best = 0;
        for (int[] p : positions) {
            int l = index.get(p[0]);
            int r = index.get(p[0] + p[1] - 1);
            int height = query(1, 0, m - 1, l, r) + p[1]; // lands on the highest point below it
            assign(1, 0, m - 1, l, r, height);
            best = Math.max(best, height);
            res.add(best);
        }
        return res;
    }

    private void push(int node) {
        if (lazy[node] != 0) {
            for (int child = 2 * node; child <= 2 * node + 1; child++) {
                tree[child] = lazy[node];
                lazy[child] = lazy[node];
            }
            lazy[node] = 0;
        }
    }

    private int query(int node, int lo, int hi, int l, int r) {
        if (r < lo || hi < l) {
            return 0;
        }
        if (l <= lo && hi <= r) {
            return tree[node];
        }
        push(node);
        int mid = (lo + hi) >>> 1;
        return Math.max(query(2 * node, lo, mid, l, r), query(2 * node + 1, mid + 1, hi, l, r));
    }

    private void assign(int node, int lo, int hi, int l, int r, int value) {
        if (r < lo || hi < l) {
            return;
        }
        if (l <= lo && hi <= r) {
            tree[node] = value;
            lazy[node] = value;
            return;
        }
        push(node);
        int mid = (lo + hi) >>> 1;
        assign(2 * node, lo, mid, l, r, value);
        assign(2 * node + 1, mid + 1, hi, l, r, value);
        tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
    }
}
