class Solution {
    public long minIncrease(int[] nums) {
        int n = nums.length;
        long[] cost = new long[n]; // raise nums[i] just above both neighbours
        for (int i = 1; i < n - 1; i++) {
            cost[i] = Math.max(0, (long) Math.max(nums[i - 1], nums[i + 1]) + 1 - nums[i]);
        }
        int m = n - 2; // candidates are 1 .. n - 2
        if (m % 2 == 1) {
            long total = 0;
            for (int i = 1; i <= n - 2; i += 2) {
                total += cost[i]; // the only way to fit the most: 1, 3, 5, ...
            }
            return total;
        }
        long[] suffixEven = new long[n + 1]; // cost of the even indices from i on
        for (int i = n - 2; i >= 1; i--) {
            suffixEven[i] = suffixEven[i + 1] + (i % 2 == 0 ? cost[i] : 0);
        }
        long best = suffixEven[1]; // all even indices: 2, 4, ..., n - 2
        long prefixOdd = 0;
        for (int i = 1; i <= n - 2; i += 2) { // odd indices up to i, then even indices from i + 3
            prefixOdd += cost[i];
            best = Math.min(best, prefixOdd + suffixEven[Math.min(i + 3, n)]);
        }
        return best;
    }
}
