class Solution {
    public long maxValue(int[] nums) {
        int n = nums.length;
        long base = 0;
        for (int i = 0; i < n; i++) {
            base += i % 2 == 0 ? nums[i] : -nums[i];
        }
        // gain(l, r) = (Q[r] - Q[l]) + nums[l] * (s(r) - s(l)), with Q[i] = sum of -2 * s(t) * nums[t] for t <= i
        final long none = Long.MIN_VALUE / 4;
        long bestIfEven = none; // max over seen l of -Q[l] + nums[l] * (+1 - s(l))
        long bestIfOdd = none; // max over seen l of -Q[l] + nums[l] * (-1 - s(l))
        long q = 0;
        long bestGain = 0; // doing nothing
        for (int i = 0; i < n; i++) {
            int s = i % 2 == 0 ? 1 : -1;
            q += -2L * s * nums[i];
            if (i > 0) { // i as the right end r
                long cand = (s == 1 ? bestIfEven : bestIfOdd);
                if (cand > none) {
                    bestGain = Math.max(bestGain, q + cand);
                }
            }
            bestIfEven = Math.max(bestIfEven, -q + (long) nums[i] * (1 - s)); // i as a left end l
            bestIfOdd = Math.max(bestIfOdd, -q + (long) nums[i] * (-1 - s));
        }
        return base + bestGain;
    }
}
