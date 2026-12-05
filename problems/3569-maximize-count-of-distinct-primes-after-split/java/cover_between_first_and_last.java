class Solution {
    private int[] mx;
    private int[] lazy;
    private int size;

    public int[] maximumCount(int[] nums, int[][] queries) {
        int n = nums.length;
        int limit = 100_001;
        boolean[] composite = new boolean[limit];
        composite[0] = true;
        composite[1] = true;
        for (int i = 2; (long) i * i < limit; i++) {
            if (!composite[i]) {
                for (int j = i * i; j < limit; j += i) {
                    composite[j] = true;
                }
            }
        }
        size = n; // splits k = 1 .. n-1: prefix nums[0..k-1], suffix nums[k..]
        mx = new int[4 * size];
        lazy = new int[4 * size];
        Map<Integer, TreeSet<Integer>> where = new HashMap<>(); // prime -> its positions
        for (int i = 0; i < n; i++) {
            if (!composite[nums[i]]) {
                where.computeIfAbsent(nums[i], z -> new TreeSet<>()).add(i);
            }
        }
        for (TreeSet<Integer> pos : where.values()) {
            cover(pos, 1);
        }
        int[] res = new int[queries.length];
        for (int t = 0; t < queries.length; t++) {
            int i = queries[t][0];
            int v = queries[t][1];
            int old = nums[i];
            if (!composite[old]) {
                TreeSet<Integer> pos = where.get(old);
                cover(pos, -1); // take out the old range, change, put it back
                pos.remove(i);
                if (pos.isEmpty()) {
                    where.remove(old);
                } else {
                    cover(pos, 1);
                }
            }
            nums[i] = v;
            if (!composite[v]) {
                TreeSet<Integer> pos = where.computeIfAbsent(v, z -> new TreeSet<>());
                if (!pos.isEmpty()) {
                    cover(pos, -1);
                }
                pos.add(i);
                cover(pos, 1);
            }
            int both = n >= 2 ? mx[1] : 0; // the root holds the best split
            res[t] = where.size() + both; // every prime once, plus those on both sides
        }
        return res;
    }

    /** A prime is on both sides for splits first + 1 .. last. */
    private void cover(TreeSet<Integer> pos, int d) {
        int first = pos.first();
        int last = pos.last();
        if (first + 1 <= last) {
            update(1, 1, size - 1, first + 1, last, d);
        }
    }

    private void update(int node, int l, int r, int a, int b, int d) {
        if (b < l || r < a) {
            return;
        }
        if (a <= l && r <= b) {
            mx[node] += d;
            lazy[node] += d;
            return;
        }
        int mid = (l + r) / 2;
        update(2 * node, l, mid, a, b, d);
        update(2 * node + 1, mid + 1, r, a, b, d);
        mx[node] = Math.max(mx[2 * node], mx[2 * node + 1]) + lazy[node];
    }
}
