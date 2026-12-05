class Solution {
    public int numRollsToTarget(int n, int k, int target) {
        final int mod = 1_000_000_007;
        int[] ways = new int[target + 1];
        ways[0] = 1;
        for (int die = 1; die <= n; die++) {
            int[] next = new int[target + 1];
            long window = 0; // ways[s - k] + ... + ways[s - 1]
            for (int s = 1; s <= target; s++) {
                window += ways[s - 1];
                if (s - k - 1 >= 0) {
                    window -= ways[s - k - 1];
                }
                next[s] = (int) (((window % mod) + mod) % mod);
            }
            ways = next;
        }
        return ways[target];
    }
}
