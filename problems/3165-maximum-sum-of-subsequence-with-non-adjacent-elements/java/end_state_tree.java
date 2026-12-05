class Solution {
    private long[][] tree; // tree[node] = {both ends off, left off, right off, both free}
    private int n;

    public int maximumSumSubsequence(int[] nums, int[][] queries) {
        n = nums.length;
        tree = new long[4 * n][4];
        build(1, 0, n - 1, nums);
        long total = 0;
        for (int[] q : queries) {
            update(1, 0, n - 1, q[0], q[1]);
            total = (total + tree[1][3]) % 1_000_000_007; // best with no restriction at the ends
        }
        return (int) total;
    }

    // index: (left end may be taken ? 2 : 0) + (right end may be taken ? 1 : 0)
    private void leaf(int node, int v) {
        tree[node] = new long[] {0, 0, 0, Math.max(0, v)};
    }

    private void pull(int node) {
        long[] l = tree[2 * node];
        long[] r = tree[2 * node + 1];
        long[] res = new long[4];
        for (int a = 0; a < 2; a++) { // may the far-left end be taken?
            for (int b = 0; b < 2; b++) { // may the far-right end be taken?
                // the inner ends meet: at most one of them may be taken
                long x = l[a * 2] + r[2 + b]; // left half's right end off
                long y = l[a * 2 + 1] + r[b]; // right half's left end off
                res[a * 2 + b] = Math.max(x, y);
            }
        }
        tree[node] = res;
    }

    private void build(int node, int lo, int hi, int[] nums) {
        if (lo == hi) {
            leaf(node, nums[lo]);
            return;
        }
        int mid = (lo + hi) / 2;
        build(2 * node, lo, mid, nums);
        build(2 * node + 1, mid + 1, hi, nums);
        pull(node);
    }

    private void update(int node, int lo, int hi, int pos, int v) {
        if (lo == hi) {
            leaf(node, v);
            return;
        }
        int mid = (lo + hi) / 2;
        if (pos <= mid) {
            update(2 * node, lo, mid, pos, v);
        } else {
            update(2 * node + 1, mid + 1, hi, pos, v);
        }
        pull(node);
    }
}
