class Solution {
    private int[] tree; // max over a range of positions of "free space ending at this obstacle"
    private int size;

    public List<Boolean> getResults(int[][] queries) {
        int maxX = 0;
        for (int[] q : queries) {
            maxX = Math.max(maxX, q[1]);
        }
        size = maxX + 1;
        tree = new int[4 * size];
        TreeSet<Integer> obstacles = new TreeSet<>();
        obstacles.add(0); // the start works like an obstacle
        for (int[] q : queries) {
            if (q[0] == 1) {
                obstacles.add(q[1]); // every obstacle that will ever exist
            }
        }
        Integer prev = null;
        for (int o : obstacles) {
            if (prev != null) {
                set(1, 0, size - 1, o, o - prev); // free space just before o
            }
            prev = o;
        }
        List<Boolean> answers = new ArrayList<>();
        for (int i = queries.length - 1; i >= 0; i--) { // backwards: obstacles disappear
            int x = queries[i][1];
            if (queries[i][0] == 1) {
                Integer before = obstacles.lower(x);
                Integer after = obstacles.higher(x);
                if (after != null) {
                    set(1, 0, size - 1, after, after - before); // two gaps merge
                }
                set(1, 0, size - 1, x, 0);
                obstacles.remove(x);
            } else {
                int sz = queries[i][2];
                int last = obstacles.floor(x);
                int space = Math.max(max(1, 0, size - 1, 0, x), x - last); // a full gap, or the part up to x
                answers.add(space >= sz);
            }
        }
        Collections.reverse(answers);
        return answers;
    }

    private void set(int node, int lo, int hi, int pos, int val) {
        if (lo == hi) {
            tree[node] = val;
            return;
        }
        int mid = (lo + hi) / 2;
        if (pos <= mid) {
            set(2 * node, lo, mid, pos, val);
        } else {
            set(2 * node + 1, mid + 1, hi, pos, val);
        }
        tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
    }

    private int max(int node, int lo, int hi, int l, int r) {
        if (r < lo || hi < l) {
            return 0;
        }
        if (l <= lo && hi <= r) {
            return tree[node];
        }
        int mid = (lo + hi) / 2;
        return Math.max(max(2 * node, lo, mid, l, r), max(2 * node + 1, mid + 1, hi, l, r));
    }
}
