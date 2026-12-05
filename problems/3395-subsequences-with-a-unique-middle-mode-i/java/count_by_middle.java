class Solution {
    public int subsequencesWithMiddleMode(int[] nums) {
        final long mod = 1_000_000_007L;
        int n = nums.length;
        Map<Integer, Integer> id = new HashMap<>(); // value -> small index
        for (int x : nums) {
            id.putIfAbsent(x, id.size());
        }
        int d = id.size();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = id.get(nums[i]);
        }
        long[] left = new long[d]; // counts before i
        long[] right = new long[d]; // counts after i
        for (int v : a) {
            right[v]++;
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            int x = a[i];
            right[x]--;
            long lx = left[x];
            long rx = right[x];
            long lo = i - lx; // non-x numbers on the left
            long ro = (n - 1 - i) - rx; // non-x numbers on the right
            // x appears at least 3 times: choose p x's on the left and q on the right, p + q >= 2
            for (int p = 0; p <= 2; p++) {
                for (int q = 0; q <= 2; q++) {
                    if (p + q >= 2) {
                        long ways = c(lx, p) * c(lo, 2 - p) % mod * (c(rx, q) * c(ro, 2 - q) % mod) % mod;
                        total = (total + ways) % mod;
                    }
                }
            }
            // x appears exactly twice: the other three must all differ
            long sameL = 0; // left pairs of non-x numbers with equal values
            long sameR = 0;
            long crossL = 0; // sum over y of right[y] * left[y] * (lo - left[y])
            long crossR = 0; // sum over y of left[y] * right[y] * (ro - right[y])
            for (int y = 0; y < d; y++) {
                if (y == x) {
                    continue;
                }
                sameL += c(left[y], 2);
                sameR += c(right[y], 2);
                crossL += right[y] * left[y] * (lo - left[y]);
                crossR += left[y] * right[y] * (ro - right[y]);
            }
            long diffL = c(lo, 2) - sameL; // left pairs with two different non-x values
            long diffR = c(ro, 2) - sameR;
            // the second x is on the left: one non-x on the left, two on the right
            long oneLeft = (lo * diffR - crossR) % mod;
            // the second x is on the right: two non-x on the left, one on the right
            long oneRight = (ro * diffL - crossL) % mod;
            total = (total + lx % mod * oneLeft + rx % mod * oneRight) % mod;
            left[x]++;
        }
        return (int) total;
    }

    private long c(long n, int k) { // n choose k for k <= 2
        if (n < k) {
            return 0;
        }
        return k == 0 ? 1 : k == 1 ? n : n * (n - 1) / 2;
    }
}
