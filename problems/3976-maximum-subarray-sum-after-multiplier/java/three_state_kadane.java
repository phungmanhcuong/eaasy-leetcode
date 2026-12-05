class Solution {
    public long maxSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long best = Long.MIN_VALUE;
        for (int op = 0; op < 2; op++) { // 0: multiply, 1: divide
            final long none = Long.MIN_VALUE / 4;
            long before = none; // summed subarray ends here, changed part not reached yet
            long inside = none; // ... ends inside the changed part
            long after = none; // ... the changed part is behind us
            for (int x : nums) {
                long changed = op == 0 ? (long) x * k : x / k; // Java division rounds toward zero, as asked
                long newAfter = Math.max(inside, after) + x;
                long newInside = Math.max(0, Math.max(before, inside)) + changed;
                long newBefore = Math.max(0, before) + x;
                before = newBefore;
                inside = newInside;
                after = newAfter;
                best = Math.max(best, Math.max(inside, after));
            }
        }
        if (n >= 2) { // the changed part can sit outside a subarray that is not the whole array
            best = Math.max(best, Math.max(kadane(nums, 0, n - 2), kadane(nums, 1, n - 1)));
        }
        return best;
    }

    private long kadane(int[] nums, int from, int to) {
        long best = Long.MIN_VALUE;
        long cur = 0;
        for (int i = from; i <= to; i++) {
            cur = Math.max(cur, 0) + nums[i];
            best = Math.max(best, cur);
        }
        return best;
    }
}
