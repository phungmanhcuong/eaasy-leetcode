class Solution {
    private long[] plain; // Fenwick tree of nums[j]
    private long[] weighted; // Fenwick tree of j * nums[j]
    private int n;

    public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {
        n = nums.length;
        plain = new long[n + 1];
        weighted = new long[n + 1];
        long[] cur = new long[n];
        for (int j = 0; j < n; j++) {
            cur[j] = nums[j];
            add(j, nums[j]);
        }
        List<Long> res = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                add(q[1], q[2] - cur[q[1]]); // add the change
                cur[q[1]] = q[2];
            } else {
                int l = q[1];
                int r = q[2];
                long s = sum(plain, r) - sum(plain, l - 1);
                long ws = sum(weighted, r) - sum(weighted, l - 1);
                res.add(ws - (long) (l - 1) * s); // weight of j is j - l + 1
            }
        }
        return res;
    }

    private void add(int j, long delta) {
        for (int i = j + 1; i <= n; i += i & -i) {
            plain[i] += delta;
            weighted[i] += delta * j;
        }
    }

    private long sum(long[] t, int j) { // positions 0 .. j
        long s = 0;
        for (int i = j + 1; i > 0; i -= i & -i) {
            s += t[i];
        }
        return s;
    }
}
