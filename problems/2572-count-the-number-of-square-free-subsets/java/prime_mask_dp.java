class Solution {
    public int squareFreeSubsets(int[] nums) {
        final long mod = 1_000_000_007;
        int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        long[] ways = new long[1 << 10]; // ways[mask]: subsets whose product uses exactly these primes
        ways[0] = 1; // the empty subset
        for (int x : nums) {
            int mask = 0;
            boolean squareFree = true;
            for (int i = 0; i < 10; i++) {
                if (x % primes[i] == 0) {
                    mask |= 1 << i;
                    if (x % (primes[i] * primes[i]) == 0) {
                        squareFree = false; // like 4, 8, 9, 12: never usable
                    }
                }
            }
            if (!squareFree) {
                continue;
            }
            for (int m = (1 << 10) - 1; m >= 0; m--) { // high to low: use x at most once
                if ((m & mask) == mask) {
                    ways[m] = (ways[m] + ways[m ^ mask]) % mod;
                }
            }
        }
        long total = 0;
        for (long w : ways) {
            total = (total + w) % mod;
        }
        return (int) ((total - 1 + mod) % mod); // without the empty subset
    }
}
