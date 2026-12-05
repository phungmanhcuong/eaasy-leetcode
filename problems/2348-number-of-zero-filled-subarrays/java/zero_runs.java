class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long total = 0;
        long run = 0;
        for (int x : nums) {
            run = x == 0 ? run + 1 : 0;
            total += run; // all-zero subarrays that end here
        }
        return total;
    }
}
