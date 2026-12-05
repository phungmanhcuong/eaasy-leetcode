class Solution {
    public long findKthSmallest(int[] coins, int k) {
        int c = coins.length;
        long[] lcmOf = new long[1 << c]; // lcm of each subset of coins (capped when too big)
        int[] size = new int[1 << c];
        long cap = 50_000_000_000L; // bigger than any possible answer
        lcmOf[0] = 1;
        for (int mask = 1; mask < (1 << c); mask++) {
            int low = Integer.numberOfTrailingZeros(mask);
            long prev = lcmOf[mask & (mask - 1)];
            size[mask] = size[mask & (mask - 1)] + 1;
            long g = gcd(prev, coins[low]);
            lcmOf[mask] = prev > cap ? cap + 1 : Math.min(cap + 1, prev / g * coins[low]);
        }
        int smallest = Integer.MAX_VALUE;
        for (int x : coins) {
            smallest = Math.min(smallest, x);
        }
        long lo = 1;
        long hi = (long) smallest * k; // the smallest coin times k is always enough
        while (lo < hi) {
            long mid = (lo + hi) / 2;
            long count = 0; // amounts up to mid that some coin can make
            for (int mask = 1; mask < (1 << c); mask++) {
                long term = mid / lcmOf[mask];
                count += size[mask] % 2 == 1 ? term : -term; // inclusion-exclusion
            }
            if (count >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
