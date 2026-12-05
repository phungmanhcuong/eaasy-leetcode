class Solution {
    private int n;
    private int[][] tree; // tree[d]: Fenwick tree counting positions with depth d

    public int[] popcountDepth(long[] nums, long[][] queries) {
        n = nums.length;
        tree = new int[6][n + 1];
        int[] depthAt = new int[n];
        for (int i = 0; i < n; i++) {
            depthAt[i] = depth(nums[i]);
            add(depthAt[i], i, 1);
        }
        List<Integer> res = new ArrayList<>();
        for (long[] q : queries) {
            if (q[0] == 1) {
                int k = (int) q[3];
                res.add(k > 5 ? 0 : count(k, (int) q[2]) - count(k, (int) q[1] - 1));
            } else {
                int i = (int) q[1];
                add(depthAt[i], i, -1); // move position i to its new depth
                depthAt[i] = depth(q[2]);
                add(depthAt[i], i, 1);
            }
        }
        int[] out = new int[res.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = res.get(i);
        }
        return out;
    }

    private int depth(long x) {
        int d = 0;
        while (x != 1) {
            x = Long.bitCount(x);
            d++;
        }
        return Math.min(d, 5); // larger depths are never asked about
    }

    private void add(int d, int i, int v) {
        for (i++; i <= n; i += i & -i) {
            tree[d][i] += v;
        }
    }

    private int count(int d, int i) { // positions 0 .. i
        int s = 0;
        for (i++; i > 0; i -= i & -i) {
            s += tree[d][i];
        }
        return s;
    }
}
