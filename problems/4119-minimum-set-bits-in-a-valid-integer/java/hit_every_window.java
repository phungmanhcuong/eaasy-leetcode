class Solution {
    public int minSetBits(int[] nums, int k) {
        final int BITS = 17;
        final int FULL = (1 << BITS) - 1;
        int n = nums.length;
        int[] zeros = new int[BITS]; // how many numbers in the window lack bit b
        boolean[] blocked = new boolean[1 << BITS]; // some window's AND lies entirely inside this set of bits
        for (int i = 0; i < n; i++) {
            for (int b = 0; b < BITS; b++) {
                if ((nums[i] >> b & 1) == 0) {
                    zeros[b]++;
                }
            }
            if (i >= k) {
                for (int b = 0; b < BITS; b++) {
                    if ((nums[i - k] >> b & 1) == 0) {
                        zeros[b]--;
                    }
                }
            }
            if (i >= k - 1) {
                int and = 0;
                for (int b = 0; b < BITS; b++) {
                    if (zeros[b] == 0) {
                        and |= 1 << b;
                    }
                }
                if (and == 0) {
                    return -1; // y & 0 is always 0
                }
                blocked[and] = true;
            }
        }
        for (int b = 0; b < BITS; b++) { // spread "contains a window's AND" to every superset
            for (int s = 0; s <= FULL; s++) {
                if ((s >> b & 1) == 1 && blocked[s ^ (1 << b)]) {
                    blocked[s] = true;
                }
            }
        }
        int best = Integer.MAX_VALUE;
        for (int y = 1; y <= FULL; y++) {
            if (!blocked[FULL ^ y]) { // no window avoids all of y's bits
                best = Math.min(best, Integer.bitCount(y));
            }
        }
        return best;
    }
}
