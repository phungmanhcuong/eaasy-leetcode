class Solution {
    public long minOperations(int[] nums) {
        long total = 0;
        for (int i = 0; i + 1 < nums.length; i++) {
            total += Math.max(0, nums[i] - nums[i + 1]); // each drop must be paid for once
        }
        return total;
    }
}
