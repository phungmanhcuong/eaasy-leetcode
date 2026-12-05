class Solution {
    public long minArraySum(int[] nums, int k) {
        long[] bestByRem = new long[k]; // smallest best[j] among prefixes with this remainder
        Arrays.fill(bestByRem, Long.MAX_VALUE);
        bestByRem[0] = 0; // the empty prefix
        long best = 0;
        long prefix = 0;
        for (int x : nums) {
            prefix += x;
            int r = (int) (prefix % k);
            long keep = best + x; // keep this number
            long drop = bestByRem[r]; // delete everything since a prefix with the same remainder
            best = Math.min(keep, drop);
            bestByRem[r] = Math.min(bestByRem[r], best);
        }
        return best;
    }
}
