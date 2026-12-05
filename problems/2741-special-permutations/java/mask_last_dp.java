class Solution {
    public int specialPerm(int[] nums) {
        final long mod = 1_000_000_007;
        int n = nums.length;
        long[][] ways = new long[1 << n][n]; // ways[mask][last]
        for (int i = 0; i < n; i++) {
            ways[1 << i][i] = 1;
        }
        for (int mask = 1; mask < (1 << n); mask++) {
            for (int last = 0; last < n; last++) {
                if (ways[mask][last] == 0) {
                    continue;
                }
                for (int next = 0; next < n; next++) {
                    if ((mask >> next & 1) == 0
                            && (nums[next] % nums[last] == 0 || nums[last] % nums[next] == 0)) { // neighbours divide
                        int m2 = mask | (1 << next);
                        ways[m2][next] = (ways[m2][next] + ways[mask][last]) % mod;
                    }
                }
            }
        }
        long total = 0;
        for (long w : ways[(1 << n) - 1]) {
            total = (total + w) % mod;
        }
        return (int) total;
    }
}
