class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Long> bestBefore = new HashMap<>(); // value -> smallest prefix sum just before a copy of it
        long prefix = 0; // sum of nums[0..j-1]
        long best = Long.MIN_VALUE;
        for (int x : nums) {
            bestBefore.merge(x, prefix, Math::min); // a subarray could start here
            prefix += x;
            for (long start : new long[] {(long) x - k, (long) x + k}) {
                Long before = bestBefore.get((int) start);
                if (start >= Integer.MIN_VALUE && start <= Integer.MAX_VALUE && before != null) {
                    best = Math.max(best, prefix - before); // from that start up to here
                }
            }
        }
        return best == Long.MIN_VALUE ? 0 : best;
    }
}
