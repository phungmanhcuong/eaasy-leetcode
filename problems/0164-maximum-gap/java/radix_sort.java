class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) {
            return 0;
        }
        int[] a = nums.clone();
        int[] buffer = new int[n];
        for (int shift = 0; shift < 32; shift += 8) { // one byte per pass, lowest first (values are non-negative)
            int[] count = new int[257];
            for (int x : a) {
                count[((x >> shift) & 0xFF) + 1]++;
            }
            for (int d = 0; d < 256; d++) {
                count[d + 1] += count[d]; // count[d]: first position for byte value d
            }
            for (int x : a) { // in order, so that the pass is stable
                buffer[count[(x >> shift) & 0xFF]++] = x;
            }
            int[] tmp = a;
            a = buffer;
            buffer = tmp;
        }
        int best = 0;
        for (int i = 1; i < n; i++) {
            best = Math.max(best, a[i] - a[i - 1]);
        }
        return best;
    }
}
