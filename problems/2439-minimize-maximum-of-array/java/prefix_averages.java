class Solution {
    public int minimizeArrayValue(int[] nums) {
        long sum = 0;
        long best = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            best = Math.max(best, (sum + i) / (i + 1)); // the first i + 1 numbers share at least this sum
        }
        return (int) best;
    }
}
