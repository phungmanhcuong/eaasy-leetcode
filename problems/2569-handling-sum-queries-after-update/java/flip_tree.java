class Solution {
    private int[] ones; // 1s in each segment
    private boolean[] flip; // a flip waiting to be pushed to the children

    public long[] handleQuery(int[] nums1, int[] nums2, int[][] queries) {
        int n = nums1.length;
        ones = new int[4 * n];
        flip = new boolean[4 * n];
        build(1, 0, n - 1, nums1);
        long sum = 0;
        for (int x : nums2) {
            sum += x;
        }
        List<Long> out = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                update(1, 0, n - 1, q[1], q[2]);
            } else if (q[0] == 2) {
                sum += (long) q[1] * ones[1]; // every 1 in nums1 adds p to its nums2 partner
            } else {
                out.add(sum);
            }
        }
        long[] res = new long[out.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = out.get(i);
        }
        return res;
    }

    private void build(int node, int lo, int hi, int[] a) {
        if (lo == hi) {
            ones[node] = a[lo];
            return;
        }
        int mid = (lo + hi) / 2;
        build(2 * node, lo, mid, a);
        build(2 * node + 1, mid + 1, hi, a);
        ones[node] = ones[2 * node] + ones[2 * node + 1];
    }

    private void apply(int node, int lo, int hi) {
        ones[node] = (hi - lo + 1) - ones[node]; // flipping turns 1s into 0s and back
        flip[node] = !flip[node];
    }

    private void update(int node, int lo, int hi, int l, int r) {
        if (r < lo || hi < l) {
            return;
        }
        if (l <= lo && hi <= r) {
            apply(node, lo, hi);
            return;
        }
        int mid = (lo + hi) / 2;
        if (flip[node]) { // pass the waiting flip down first
            apply(2 * node, lo, mid);
            apply(2 * node + 1, mid + 1, hi);
            flip[node] = false;
        }
        update(2 * node, lo, mid, l, r);
        update(2 * node + 1, mid + 1, hi, l, r);
        ones[node] = ones[2 * node] + ones[2 * node + 1];
    }
}
