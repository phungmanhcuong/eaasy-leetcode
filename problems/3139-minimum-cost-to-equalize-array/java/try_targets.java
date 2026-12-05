class Solution {
    public int minCostToEqualizeArray(int[] nums, int cost1, int cost2) {
        final long mod = 1_000_000_007;
        int n = nums.length;
        long max = 0;
        long min = Long.MAX_VALUE;
        long sum = 0;
        for (int x : nums) {
            max = Math.max(max, x);
            min = Math.min(min, x);
            sum += x;
        }
        long gaps = max * n - sum; // +1s needed to reach max
        if (2L * cost1 <= cost2 || n <= 2) {
            return (int) (gaps * cost1 % mod); // pairs never help (or cannot help with 2 numbers)
        }
        long best = Long.MAX_VALUE;
        for (long t = max; t <= 2 * max; t++) { // final value
            long total = gaps + (t - max) * n; // +1s needed in all
            long biggest = (max - min) + (t - max); // +1s needed by the smallest number
            long cost;
            if (biggest <= total - biggest) {
                cost = total / 2 * cost2 + (total % 2) * cost1; // almost everything pairs up
            } else {
                long pairs = total - biggest; // the smallest number pairs with everyone else
                cost = pairs * cost2 + (biggest - pairs) * cost1;
            }
            best = Math.min(best, cost);
        }
        return (int) (best % mod);
    }
}
