class Solution {
    private static final long MOD = 1_000_000_007L;

    public int xorAfterQueries(int[] nums, int[][] queries) {
        int n = nums.length;
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = nums[i];
        }
        int limit = Math.max(1, (int) Math.sqrt(n)); // steps below this are "small"
        Map<Integer, List<int[]>> small = new HashMap<>();
        for (int[] q : queries) {
            if (q[2] >= limit) {
                for (int i = q[0]; i <= q[1]; i += q[2]) { // few indexes: apply directly
                    a[i] = a[i] * q[3] % MOD;
                }
            } else {
                small.computeIfAbsent(q[2], z -> new ArrayList<>()).add(q);
            }
        }
        for (Map.Entry<Integer, List<int[]>> e : small.entrySet()) {
            int k = e.getKey();
            long[] mark = new long[n];
            Arrays.fill(mark, 1);
            for (int[] q : e.getValue()) {
                mark[q[0]] = mark[q[0]] * q[3] % MOD; // the run starts here
                int stop = q[0] + ((q[1] - q[0]) / k + 1) * k; // first index past the run
                if (stop < n) {
                    mark[stop] = mark[stop] * power(q[3], MOD - 2) % MOD; // and ends here
                }
            }
            for (int i = 0; i < n; i++) {
                if (i >= k) {
                    mark[i] = mark[i] * mark[i - k] % MOD; // carry along every k-th position
                }
                a[i] = a[i] * mark[i] % MOD;
            }
        }
        long x = 0;
        for (long v : a) {
            x ^= v;
        }
        return (int) x;
    }

    private long power(long b, long e) {
        long r = 1;
        b %= MOD;
        while (e > 0) {
            if ((e & 1) == 1) {
                r = r * b % MOD;
            }
            b = b * b % MOD;
            e >>= 1;
        }
        return r;
    }
}
