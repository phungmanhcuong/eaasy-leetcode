class Solution {
    public long maxSubarraySum(int[] nums, int k) {
        long[] smallest = new long[k]; // smallest prefix sum seen at each position mod k
        Arrays.fill(smallest, Long.MAX_VALUE / 2);
        smallest[0] = 0; // the empty prefix, position 0
        long prefix = 0;
        long best = Long.MIN_VALUE;
        for (int j = 0; j < nums.length; j++) {
            prefix += nums[j];
            int r = (j + 1) % k; // this prefix ends at position j + 1
            best = Math.max(best, prefix - smallest[r]); // length (j + 1 - i) is a multiple of k
            smallest[r] = Math.min(smallest[r], prefix);
        }
        return best;
    }
}
