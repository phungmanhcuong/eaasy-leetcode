class Solution {
    public long maximumScore(int[] nums, int k) {
        int n = nums.length;
        int top = 0; // index of the largest number
        for (int i = 1; i < n; i++) {
            if (nums[i] > nums[top]) {
                top = i;
            }
        }
        long best = 0;
        for (int start : new int[] {top, (top + 1) % n}) { // cut just before or just after it
            int[] line = new int[n];
            for (int i = 0; i < n; i++) {
                line[i] = nums[(start + i) % n];
            }
            best = Math.max(best, straight(line, k));
        }
        return best;
    }

    /** Best total of up to k non-overlapping (plus one, minus one) pairs, in order. */
    private long straight(int[] a, int k) {
        final long none = Long.MIN_VALUE / 4;
        long[] free = new long[k + 1]; // free[j]: j pairs done, nothing open
        long[] plus = new long[k + 1]; // a plus taken, waiting for its minus
        long[] minus = new long[k + 1]; // a minus taken, waiting for its plus
        Arrays.fill(free, none);
        Arrays.fill(plus, none);
        Arrays.fill(minus, none);
        free[0] = 0;
        for (int x : a) {
            long[] before = free.clone(); // a number may close a pair or open one, not both
            for (int j = k - 1; j >= 0; j--) {
                if (plus[j] > none) {
                    free[j + 1] = Math.max(free[j + 1], plus[j] - x); // close with a minus
                }
                if (minus[j] > none) {
                    free[j + 1] = Math.max(free[j + 1], minus[j] + x); // close with a plus
                }
            }
            for (int j = 0; j < k; j++) {
                if (before[j] > none) {
                    plus[j] = Math.max(plus[j], before[j] + x); // open with a plus
                    minus[j] = Math.max(minus[j], before[j] - x); // open with a minus
                }
            }
        }
        long best = 0;
        for (long v : free) {
            best = Math.max(best, v);
        }
        return best;
    }
}
