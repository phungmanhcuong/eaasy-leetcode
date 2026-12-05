class Solution {
    public int kInversePairs(int n, int k) {
        final int mod = 1_000_000_007;
        long[] ways = new long[k + 1];
        ways[0] = 1;
        for (int size = 2; size <= n; size++) {
            long[] next = new long[k + 1];
            for (int j = 0; j <= k; j++) {
                long sum = 0;
                // the largest element is placed so that it creates `added` new inversions (0 .. size - 1)
                for (int added = 0; added < size && added <= j; added++) {
                    sum += ways[j - added];
                }
                next[j] = sum % mod;
            }
            ways = next;
        }
        return (int) ways[k];
    }
}
