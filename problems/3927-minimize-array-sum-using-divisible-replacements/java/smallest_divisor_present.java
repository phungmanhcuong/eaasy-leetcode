class Solution {
    public long minArraySum(int[] nums) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        boolean[] present = new boolean[max + 1];
        for (int x : nums) {
            present[x] = true;
        }
        int[] best = new int[max + 1]; // smallest present value dividing m (0 = none yet)
        for (int d = 1; d <= max; d++) {
            if (!present[d]) {
                continue;
            }
            for (int m = d; m <= max; m += d) {
                if (best[m] == 0) {
                    best[m] = d; // values come in increasing order, so the first one is the smallest
                }
            }
        }
        long total = 0;
        for (int x : nums) {
            total += best[x];
        }
        return total;
    }
}
