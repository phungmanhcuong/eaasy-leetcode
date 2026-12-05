class Solution {
    public long maximizeXorAndXor(int[] nums) {
        int n = nums.length;
        int full = (1 << n) - 1;
        int[] andOf = new int[1 << n]; // AND of each set (0 for the empty set)
        int[] xorOf = new int[1 << n];
        for (int mask = 1; mask <= full; mask++) {
            int low = Integer.numberOfTrailingZeros(mask);
            int rest = mask & (mask - 1);
            andOf[mask] = rest == 0 ? nums[low] : andOf[rest] & nums[low];
            xorOf[mask] = xorOf[rest] ^ nums[low];
        }
        long best = 0;
        for (int b = 0; b <= full; b++) { // B: the AND part
            int r = full & ~b; // the rest splits into A and C
            int t = xorOf[r];
            int[] basis = new int[31];
            for (int i = 0; i < n; i++) {
                if ((r >> i & 1) == 1) {
                    int v = nums[i] & ~t; // only bits where T is 0 matter
                    for (int bit = 30; bit >= 0 && v != 0; bit--) {
                        if ((v >> bit & 1) == 0) {
                            continue;
                        }
                        if (basis[bit] == 0) {
                            basis[bit] = v;
                            v = 0;
                        } else {
                            v ^= basis[bit];
                        }
                    }
                }
            }
            int x = 0; // largest reachable XOR on those bits
            for (int bit = 30; bit >= 0; bit--) {
                if (basis[bit] != 0 && (x ^ basis[bit]) > x) {
                    x ^= basis[bit];
                }
            }
            best = Math.max(best, (long) andOf[b] + t + 2L * x); // XOR(A) + XOR(C) = T + 2x
        }
        return best;
    }
}
