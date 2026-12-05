class Solution {
    public long maxSumTrionic(int[] nums) {
        final long none = Long.MIN_VALUE / 4;
        long rise = none; // best sum ending here, still in the first rise (2+ numbers)
        long fall = none; // ... in the fall that follows a rise
        long rise2 = none; // ... in the final rise
        long best = none;
        for (int i = 1; i < nums.length; i++) {
            long a = nums[i - 1];
            long b = nums[i];
            long nRise = none;
            long nFall = none;
            long nRise2 = none;
            if (a < b) {
                nRise = Math.max(rise, a) + b; // extend, or start fresh with a, b
                long from = Math.max(rise2, fall);
                if (from > none) {
                    nRise2 = from + b; // continue the final rise, or begin it after the fall
                }
            } else if (a > b) {
                long from = Math.max(fall, rise);
                if (from > none) {
                    nFall = from + b; // continue the fall, or begin it after the first rise
                }
            } // equal neighbours: everything breaks
            rise = nRise;
            fall = nFall;
            rise2 = nRise2;
            best = Math.max(best, rise2);
        }
        return best;
    }
}
