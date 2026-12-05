class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pn = new long[n + 1]; // prefix sums of nums
        long[] pc = new long[n + 1]; // prefix sums of cost
        for (int i = 0; i < n; i++) {
            pn[i + 1] = pn[i] + nums[i];
            pc[i + 1] = pc[i] + cost[i];
        }
        long[] best = new long[n + 1]; // best[r]: least cost to split the first r numbers
        Arrays.fill(best, Long.MAX_VALUE);
        best[0] = 0;
        for (int r = 1; r <= n; r++) {
            for (int l = 0; l < r; l++) { // the last piece is l .. r-1
                long piece = pn[r] * (pc[r] - pc[l]) + (long) k * (pc[n] - pc[l]); // k part: everything from l on
                best[r] = Math.min(best[r], best[l] + piece);
            }
        }
        return best[n];
    }
}
