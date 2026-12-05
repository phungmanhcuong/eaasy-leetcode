class Solution {
    public int kInversePairs(int n, int k) {
        final int mod = 1_000_000_007;
        int[] ways = new int[k + 1]; // ways[j]: permutations of the current size with exactly j inversions
        ways[0] = 1; // size 1
        for (int size = 2; size <= n; size++) {
            int[] next = new int[k + 1];
            long window = 0; // sum of ways[j - (size - 1) .. j]
            for (int j = 0; j <= k; j++) {
                window += ways[j];
                if (j >= size) {
                    window -= ways[j - size]; // more than size - 1 new inversions is impossible
                }
                next[j] = (int) (window % mod);
            }
            ways = next;
        }
        return ways[k];
    }
}
