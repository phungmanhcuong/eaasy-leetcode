class Solution {
    public int minimumIncrements(int[] nums, int[] target) {
        int t = target.length;
        int full = (1 << t) - 1;
        long[] lcmOf = new long[1 << t]; // lcm of each set of targets
        lcmOf[0] = 1;
        for (int mask = 1; mask <= full; mask++) {
            int low = Integer.numberOfTrailingZeros(mask);
            long a = lcmOf[mask & (mask - 1)];
            long b = target[low];
            lcmOf[mask] = a / gcd(a, b) * b;
        }
        long inf = Long.MAX_VALUE / 4;
        long[] best = new long[1 << t]; // least cost so the targets in mask are covered
        Arrays.fill(best, inf);
        best[0] = 0;
        for (int x : nums) {
            long[] next = best.clone(); // this number may cover nothing
            for (int sub = 1; sub <= full; sub++) {
                long l = lcmOf[sub];
                long cost = (l - x % l) % l; // step up to the next multiple of the lcm
                for (int mask = 0; mask <= full; mask++) {
                    if (best[mask] < inf) {
                        next[mask | sub] = Math.min(next[mask | sub], best[mask] + cost);
                    }
                }
            }
            best = next;
        }
        return (int) best[full];
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
