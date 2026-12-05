class Solution {
    public int numberOfGoodSubsets(int[] nums) {
        final long mod = 1_000_000_007;
        int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        long[] count = new long[31];
        for (int x : nums) {
            count[x]++;
        }
        long[] ways = new long[1 << 10]; // ways[mask]: chosen numbers (no 1s) using exactly these primes
        ways[0] = 1;
        for (int x = 2; x <= 30; x++) {
            if (count[x] == 0) {
                continue;
            }
            int mask = 0;
            boolean squareFree = true;
            for (int i = 0; i < 10; i++) {
                if (x % primes[i] == 0) {
                    mask |= 1 << i;
                    if (x % (primes[i] * primes[i]) == 0) {
                        squareFree = false; // like 4 or 12: a prime used twice
                    }
                }
            }
            if (!squareFree) {
                continue;
            }
            for (int m = (1 << 10) - 1; m >= 0; m--) { // high to low: each value used at most once
                if ((m & mask) == mask) {
                    ways[m] = (ways[m] + ways[m ^ mask] * count[x]) % mod; // any one of its copies
                }
            }
        }
        long total = 0;
        for (int m = 1; m < (1 << 10); m++) {
            total = (total + ways[m]) % mod;
        }
        for (long i = 0; i < count[1]; i++) {
            total = total * 2 % mod; // each 1 can be added or not
        }
        return (int) total;
    }
}
