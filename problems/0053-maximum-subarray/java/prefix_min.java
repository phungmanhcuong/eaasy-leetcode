class Solution {
    public int maxSubArray(int[] nums) {
        int best = Integer.MIN_VALUE;
        int prefix = 0; // sum of nums[0..i]
        int minPrefix = 0; // the smallest prefix sum before i (the empty prefix counts: 0)
        for (int x : nums) {
            prefix += x;
            best = Math.max(best, prefix - minPrefix); // best subarray ending here
            minPrefix = Math.min(minPrefix, prefix);
        }
        return best;
    }
}
