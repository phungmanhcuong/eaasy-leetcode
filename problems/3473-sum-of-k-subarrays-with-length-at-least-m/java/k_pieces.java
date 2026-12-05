class Solution {
    public int maxSum(int[] nums, int k, int m) {
        int n = nums.length;
        final long none = Long.MIN_VALUE / 4;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        long[] prev = new long[n + 1]; // best with t - 1 pieces inside the first i numbers (t - 1 = 0: 0)
        for (int t = 1; t <= k; t++) {
            long[] cur = new long[n + 1];
            Arrays.fill(cur, none);
            long run = none; // max of prev[j] - prefix[j] over allowed starts j
            for (int i = t * m; i <= n; i++) {
                int j = i - m; // the newest start that leaves a piece of length m
                if (prev[j] > none) {
                    run = Math.max(run, prev[j] - prefix[j]);
                }
                long take = run > none ? run + prefix[i] : none; // the t-th piece ends at i
                cur[i] = Math.max(cur[i - 1], take);
            }
            prev = cur;
        }
        return (int) prev[n];
    }
}
