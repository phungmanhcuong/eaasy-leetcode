class Solution {
    public int maximumAND(int[] nums, int k, int m) {
        long ans = 0;
        long[] cost = new long[nums.length];
        for (int bit = 31; bit >= 0; bit--) {
            long want = ans | (1L << bit); // try to add this bit
            for (int i = 0; i < nums.length; i++) {
                cost[i] = raiseCost(nums[i], want);
            }
            long[] c = cost.clone();
            Arrays.sort(c);
            long total = 0;
            for (int i = 0; i < m && total <= k; i++) {
                total += c[i]; // the m cheapest numbers
            }
            if (total <= k) {
                ans = want;
            }
        }
        return (int) ans;
    }

    /** Smallest increase that makes x contain every bit of want. */
    private long raiseCost(long x, long want) {
        if ((x & want) == want) {
            return 0;
        }
        int p = 63 - Long.numberOfLeadingZeros(want & ~x); // the highest wanted bit x is missing
        long y = ((x >> p) | 1) << p; // set that bit, clear everything below it
        y |= want & ((1L << p) - 1); // then add the wanted lower bits
        return y - x;
    }
}
