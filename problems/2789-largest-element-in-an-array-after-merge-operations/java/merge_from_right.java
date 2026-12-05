class Solution {
    public long maxArrayValue(int[] nums) {
        long cur = nums[nums.length - 1]; // the value being built at the right
        long best = cur;
        for (int i = nums.length - 2; i >= 0; i--) {
            cur = nums[i] <= cur ? cur + nums[i] : nums[i]; // merge, or start over
            best = Math.max(best, cur);
        }
        return best;
    }
}
