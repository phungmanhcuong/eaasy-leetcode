class Solution {
    public int countValidSubsets(int[] parent, int[] nums, int k) {
        final long mod = 1_000_000_007L;
        int n = parent.length;
        long[][] skip = new long[n][k]; // subsets of the subtree without the node, by sum mod k
        long[][] take = new long[n][k]; // subsets of the subtree with the node
        for (int v = 0; v < n; v++) {
            skip[v][0] = 1; // the empty set
            take[v][(int) (nums[v] % k)] = 1; // just the node
        }
        for (int v = n - 1; v >= 1; v--) { // children have larger labels, so they are finished first
            int p = parent[v];
            long[] both = new long[k];
            for (int r = 0; r < k; r++) {
                both[r] = (skip[v][r] + take[v][r]) % mod;
            }
            skip[p] = combine(skip[p], both, k, mod); // parent skipped: the child may do anything
            take[p] = combine(take[p], skip[v], k, mod); // parent taken: the child must be skipped
        }
        return (int) ((skip[0][0] + take[0][0] - 1 + mod) % mod); // drop the empty set
    }

    private long[] combine(long[] a, long[] b, int k, long mod) {
        long[] res = new long[k];
        for (int x = 0; x < k; x++) {
            if (a[x] == 0) {
                continue;
            }
            for (int y = 0; y < k; y++) {
                res[(x + y) % k] = (res[(x + y) % k] + a[x] * b[y]) % mod;
            }
        }
        return res;
    }
}
