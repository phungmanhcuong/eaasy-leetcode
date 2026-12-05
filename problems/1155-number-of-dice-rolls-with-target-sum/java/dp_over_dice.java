class Solution {
    public int numRollsToTarget(int n, int k, int target) {
        final int mod = 1_000_000_007;
        int[] ways = new int[target + 1]; // ways[s]: rolls of the dice used so far that sum to s
        ways[0] = 1;
        for (int die = 1; die <= n; die++) {
            int[] next = new int[target + 1];
            for (int s = 1; s <= target; s++) {
                long total = 0;
                for (int face = 1; face <= k && face <= s; face++) {
                    total += ways[s - face]; // the new die shows `face`
                }
                next[s] = (int) (total % mod);
            }
            ways = next;
        }
        return ways[target];
    }
}
